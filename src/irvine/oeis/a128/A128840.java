package irvine.oeis.a128;

import irvine.oeis.a005.A005408;
import irvine.oeis.cons.ConcatenationConvergents;

/**
 * A128840 Denominators of the continued fraction convergents of the decimal concatenation of the odd natural numbers.
 * @author Gregory Morse
 */
public class A128840 extends ConcatenationConvergents {

  /** Construct the sequence. */
  public A128840() {
    super(1, new A005408(), false, true);
  }
}
