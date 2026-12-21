package irvine.oeis.a128;

import irvine.oeis.a011.A011557;
import irvine.oeis.cons.ConcatenationConvergents;

/**
 * A128876 Denominator of the continued fraction convergents of the decimal concatenation of the powers of 10.
 * @author Gregory Morse
 */
public class A128876 extends ConcatenationConvergents {

  /** Construct the sequence. */
  public A128876() {
    super(0, new A011557(), false, false);
  }
}
