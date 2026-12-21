package com.wangyuran.travel.traveljava.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wangyuran.travel.traveljava.common.Result;
import com.wangyuran.travel.traveljava.common.UserContext;
import com.wangyuran.travel.traveljava.dto.TripSaveDTO;
import com.wangyuran.travel.traveljava.service.TripService;
import com.wangyuran.travel.traveljava.vo.TripConfirmVO;
import com.wangyuran.travel.traveljava.vo.TripDetailVO;
import com.wangyuran.travel.traveljava.vo.TripSaveVO;
import com.wangyuran.travel.traveljava.vo.TripVO;

import java.util.List;

/** 行程接口（契约 §4.1~§4.3） */
@RestController
@RequestMapping("/api/trips")
@RequiredArgsConstructor
public class TripController {

    private final TripService tripService;

    @PostMapping
    public Result<TripSaveVO> save(@Valid @RequestBody TripSaveDTO dto) {
        return Result.ok(tripService.save(UserContext.requireUid(), dto));
    }

    @GetMapping
    public Result<List<TripVO>> list() {
        return Result.ok(tripService.list(UserContext.requireUid()));
    }

    @GetMapping("/{id}")
    public Result<TripDetailVO> detail(@PathVariable long id) {
        return Result.ok(tripService.detail(UserContext.requireUid(), id));
    }

    @PostMapping("/{id}/confirm")
    public Result<TripConfirmVO> confirm(@PathVariable long id) {
        return Result.ok(tripService.confirm(UserContext.requireUid(), id));
    }

    @org.springframework.web.bind.annotation.DeleteMapping("/{id}")
    public Result<com.wangyuran.travel.traveljava.vo.TripCancelVO> cancel(@PathVariable long id) {
        return Result.ok(tripService.cancelTrip(UserContext.requireUid(), id));
    }
}
