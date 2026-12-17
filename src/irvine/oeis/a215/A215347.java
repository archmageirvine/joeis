package irvine.oeis.a215;

import irvine.oeis.gf.EgfSequence;

/**
 * A215347 n-th derivative of cos(x)^x at x=0.
 *
 * E.g.f.: cos(x)^x
 * @author Georg Fischer
 */
public class A215347 extends EgfSequence {

  /** Construct the sequence. */
  public A215347() {
    super(0, "exp((log(cos(x))*x))");
  }
}
