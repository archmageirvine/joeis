package irvine.oeis.a128;

import irvine.oeis.a005.A005843;
import irvine.oeis.cons.ConcatenationConvergents;

/**
 * A128843 Denominators of the continued fraction convergents of the decimal concatenation of the even natural numbers.
 * @author Gregory Morse
 */
public class A128843 extends ConcatenationConvergents {

  /** Construct the sequence. */
  public A128843() {
    super(0, new A005843(), false, true);
  }
}
