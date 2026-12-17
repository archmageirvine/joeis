package irvine.oeis.a186;

import irvine.oeis.gf.EgfSequence;

/**
 * A186247 n-th derivative of sec(x)^x at x=0.
 *
 * E.g.f.: cos(x)^(-x)
 * @author Georg Fischer
 */
public class A186247 extends EgfSequence {

  /** Construct the sequence. */
  public A186247() {
    super(0, "exp((log(cos(x))*(-x)))");
  }
}
