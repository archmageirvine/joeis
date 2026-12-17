package irvine.oeis.a215;

import irvine.oeis.gf.EgfSequence;

/**
 * A215586 n-th derivative of cos(x)^tan(x) at x=0.
 *
 * E.g.f.: cos(x)^tan(x)
 * @author Georg Fischer
 */
public class A215586 extends EgfSequence {

  /** Construct the sequence. */
  public A215586() {
    super(0, "exp((log(cos(x))*tan(x)))");
  }
}
