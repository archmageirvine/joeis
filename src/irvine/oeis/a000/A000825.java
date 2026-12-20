package irvine.oeis.a000;

import irvine.oeis.gf.EgfSequence;

/**
 * A000825 Expansion of cos x (1 + sin x ) /cos 2x.
 * @author Sean A. Irvine
 */
public class A000825 extends EgfSequence {

  /** Construct the sequence. */
  public A000825() {
    super(0, "cos(x)*(1+sin(x))/cos(2*x)");
  }
}
