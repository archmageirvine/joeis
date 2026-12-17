package irvine.oeis.a120;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A120500 Times in hours,minutes and seconds (to the nearest second) at which the smoothly crossing minute and hour hands of an analog clock coincide, over a period of one complete 12-hour sweep of the hour hand.
 * @author Georg Fischer
 */
public class A120500 extends FiniteSequence {

  /** Construct the sequence. */
  public A120500() {
    // The minute hand gains 11 revolutions in 43200 seconds.
    super(0, FINITE, IntStream.range(0, 12).map(k -> (43200 * k + 5) / 11).map(s -> 10000 * (s / 3600) + 100 * (s / 60 % 60) + s % 60).toArray());
  }
}
