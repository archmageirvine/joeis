package irvine.oeis.a152;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.FilterSequence;

/**
 * A152442 n is included if the largest divisor of n that is coprime to d(n) is a composite, where d(n) is the number of divisors of n.
 * @author Gregory Morse
 */
public class A152442 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A152442() {
    super(1, 1, n -> FilterSequence.COMPOSITE.test(A152443.largest(n, false)));
  }
}
