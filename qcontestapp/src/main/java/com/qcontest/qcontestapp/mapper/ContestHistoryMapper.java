package com.qcontest.qcontestapp.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

import com.qcontest.qcontestapp.dto.response.LeaderboardResponse;
import com.qcontest.qcontestapp.entity.ContestHistory;

@Mapper(componentModel = "spring", uses = {UserMapper.class, ContestMapper.class})
public abstract class ContestHistoryMapper {
    
    @Autowired
    protected UserMapper userMapper;
    
    @Autowired
    protected ContestMapper contestMapper;
    
    public LeaderboardResponse toLeaderboardResponse(Long contestId, String contestName, List<ContestHistory> histories) {
        if (histories == null) return null;
        
        List<LeaderboardResponse.LeaderboardEntry> entries = histories.stream()
                .map(this::toLeaderboardEntry)
                .collect(Collectors.toList());
        
        return LeaderboardResponse.builder()
                .contestId(contestId)
                .contestName(contestName)
                .leaderboard(entries)
                .build();
    }
    
    @Mapping(target = "rank", source = "rank")
    @Mapping(target = "userId", expression = "java(history.getUser() != null ? history.getUser().getId() : null)")
    @Mapping(target = "username", expression = "java(history.getUser() != null ? history.getUser().getUsername() : null)")
    @Mapping(target = "score", source = "score")
    public abstract LeaderboardResponse.LeaderboardEntry toLeaderboardEntry(ContestHistory history);
    
    public abstract List<LeaderboardResponse.LeaderboardEntry> toLeaderboardEntryList(List<ContestHistory> histories);
}