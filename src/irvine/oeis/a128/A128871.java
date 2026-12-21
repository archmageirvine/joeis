package irvine.oeis.a128;

import irvine.oeis.a000.A000045;
import irvine.oeis.cons.ConcatenationConvergents;

/**
 * A128871 Numerator of the continued fraction convergents of the decimal concatenation of the Fibonacci numbers.
 * @author Gregory Morse
 */
public class A128871 extends ConcatenationConvergents {

  /** Construct the sequence. */
  public A128871() {
    super(0, new A000045(), true, false);
  }
}
