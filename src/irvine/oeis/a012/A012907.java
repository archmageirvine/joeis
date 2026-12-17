package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012907 Expansion of e.g.f. arctanh(arcsin(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A012907 extends EgfSequence {

  /** Construct the sequence. */
  public A012907() {
    super(0, "atanh((asin(x)+log(1+x)))");
  }
}
