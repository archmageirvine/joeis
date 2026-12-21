package irvine.oeis.a128;

import irvine.oeis.a000.A000079;
import irvine.oeis.cons.ConcatenationConvergents;

/**
 * A128875 Denominator of the continued fraction convergents of the decimal concatenation of the powers of 2.
 * @author Gregory Morse
 */
public class A128875 extends ConcatenationConvergents {

  /** Construct the sequence. */
  public A128875() {
    super(0, new A000079(), false, false);
  }
}
