package irvine.oeis.a178;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A178181 Minute with hour hand overlap problem on analog clock.
 * @author Georg Fischer
 */
public class A178181 extends FiniteSequence {

  /** Construct the sequence. */
  public A178181() {
    super(0, FINITE, IntStream.range(0, 11).map(k -> 60 * k / 11).toArray());
  }
}
