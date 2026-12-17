package irvine.oeis.a004;

import irvine.factor.factor.Jaguar;
import irvine.oeis.FiniteSequence;

/**
 * A004729 Divisors of 2^32 - 1 (for a(1) to a(31), the 31 known regular polygons with an odd number of sides constructible with ruler and compass).
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A004729 extends FiniteSequence {

  /** Construct the sequence. */
  public A004729() {
    super(0, FINITE, Jaguar.factor((1L << 32) - 1).divisorsSorted());
  }
}
