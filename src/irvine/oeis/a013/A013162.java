package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013162 Expansion of e.g.f. arcsinh(arctanh(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A013162 extends EgfSequence {

  /** Construct the sequence. */
  public A013162() {
    super(0, "asinh((atanh(x)+log(1+x)))");
  }
}
