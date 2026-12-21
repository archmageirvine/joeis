package irvine.oeis.a128;

import irvine.oeis.a006.A006450;
import irvine.oeis.cons.ConcatenationConvergents;

/**
 * A128851 Denominators of the continued fraction convergents of the decimal concatenation of the prime-indexed primes.
 * @author Gregory Morse
 */
public class A128851 extends ConcatenationConvergents {

  /** Construct the sequence. */
  public A128851() {
    super(0, new A006450(), false, false);
  }
}
