package irvine.oeis.a128;

import irvine.oeis.a001.A001359;
import irvine.oeis.cons.ConcatenationConvergents;

/**
 * A128845 Denominators of the continued fraction convergents of the decimal concatenation of the lower bound of twin primes.
 * @author Gregory Morse
 */
public class A128845 extends ConcatenationConvergents {

  /** Construct the sequence. */
  public A128845() {
    super(0, new A001359(), false, false);
  }
}
