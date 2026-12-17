package irvine.oeis.a183;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A183032 Seconds (rounded down) at which the minute hand overlaps with hour hand on the analog clock.
 * @author Georg Fischer
 */
public class A183032 extends FiniteSequence {

  /** Construct the sequence. */
  public A183032() {
    super(0, FINITE, IntStream.range(0, 11).map(k -> 3600 * k / 11 % 60).toArray());
  }
}
