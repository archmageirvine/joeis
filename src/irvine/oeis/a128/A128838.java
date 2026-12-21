package irvine.oeis.a128;

import irvine.oeis.a001.A001477;
import irvine.oeis.cons.ConcatenationConvergents;

/**
 * A128838 Denominators of the continued fraction convergents of the decimal concatenation of the natural numbers.
 * @author Gregory Morse
 */
public class A128838 extends ConcatenationConvergents {

  /** Construct the sequence. */
  public A128838() {
    super(0, new A001477(), false, false);
  }
}
