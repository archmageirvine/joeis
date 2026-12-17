package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013075 Expansion of e.g.f. arcsinh(arcsinh(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A013075 extends EgfSequence {

  /** Construct the sequence. */
  public A013075() {
    super(0, "asinh((asinh(x)+log(1+x)))");
  }
}
