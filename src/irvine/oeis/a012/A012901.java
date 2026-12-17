package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012901 Expansion of e.g.f. tan(arcsin(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A012901 extends EgfSequence {

  /** Construct the sequence. */
  public A012901() {
    super(0, "tan((asin(x)+log(1+x)))");
  }
}
