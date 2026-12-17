package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013071 Expansion of e.g.f. arcsin(arcsinh(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A013071 extends EgfSequence {

  /** Construct the sequence. */
  public A013071() {
    super(0, "asin((asinh(x)+log(1+x)))");
  }
}
