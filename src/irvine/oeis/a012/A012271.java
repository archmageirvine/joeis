package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012271 Expansion of e.g.f. arcsinh(log(x+1)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012271 extends EgfSequence {

  /** Construct the sequence. */
  public A012271() {
    super(0, "asinh((log(1+x)^2))");
  }
}
