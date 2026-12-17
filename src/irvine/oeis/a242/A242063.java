package irvine.oeis.a242;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A242063 Analog clock times where the minute hand is on the hour hand (in hhmm format).
 * @author Georg Fischer
 */
public class A242063 extends FiniteSequence {

  /** Construct the sequence. */
  public A242063() {
    super(1, FINITE, IntStream.range(0, 11).map(k -> 100 * k + (60 * k + 5) / 11).toArray());
  }
}
