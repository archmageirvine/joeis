package irvine.oeis.a128;

import irvine.oeis.a005.A005408;
import irvine.oeis.cons.ConcatenationConvergents;

/**
 * A128839 Numerators of the continued fraction convergents of the decimal concatenation of the odd natural numbers.
 * @author Gregory Morse
 */
public class A128839 extends ConcatenationConvergents {

  /** Construct the sequence. */
  public A128839() {
    super(1, new A005408(), true, true);
  }
}
