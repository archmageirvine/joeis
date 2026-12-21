package irvine.oeis.a128;

import irvine.oeis.a006.A006512;
import irvine.oeis.cons.ConcatenationConvergents;

/**
 * A128847 Denominators of the continued fraction convergents of the decimal concatenation of the upper bounds of twin primes.
 * @author Gregory Morse
 */
public class A128847 extends ConcatenationConvergents {

  /** Construct the sequence. */
  public A128847() {
    super(0, new A006512(), false, false);
  }
}
