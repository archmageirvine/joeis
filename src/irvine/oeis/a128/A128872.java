package irvine.oeis.a128;

import irvine.oeis.a000.A000045;
import irvine.oeis.cons.ConcatenationConvergents;

/**
 * A128872 Denominator of the continued fraction convergents of the decimal concatenation of the Fibonacci numbers.
 * @author Gregory Morse
 */
public class A128872 extends ConcatenationConvergents {

  /** Construct the sequence. */
  public A128872() {
    super(0, new A000045(), false, false);
  }
}
