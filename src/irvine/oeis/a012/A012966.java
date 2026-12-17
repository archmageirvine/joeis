package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012966 Expansion of e.g.f. arcsinh(arctan(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A012966 extends EgfSequence {

  /** Construct the sequence. */
  public A012966() {
    super(0, "asinh((atan(x)+log(1+x)))");
  }
}
