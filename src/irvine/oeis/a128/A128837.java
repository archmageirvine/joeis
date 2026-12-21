package irvine.oeis.a128;

import irvine.oeis.a001.A001477;
import irvine.oeis.cons.ConcatenationConvergents;

/**
 * A128837 Numerator of the continued fraction convergents of the decimal concatenation of the natural numbers.
 * @author Gregory Morse
 */
public class A128837 extends ConcatenationConvergents {

  /** Construct the sequence. */
  public A128837() {
    super(0, new A001477(), true, false);
  }
}
