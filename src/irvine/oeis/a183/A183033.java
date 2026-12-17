package irvine.oeis.a183;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A183033 Minute with hour hand overlap problem on analog clock. Fractions of seconds.
 * @author Georg Fischer
 */
public class A183033 extends FiniteSequence {

  /** Construct the sequence. */
  public A183033() {
    super(0, FINITE, IntStream.range(0, 11).map(k -> 3600 * k % 11).toArray());
  }
}
