package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012961 Expansion of e.g.f. sin(arctan(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A012961 extends EgfSequence {

  /** Construct the sequence. */
  public A012961() {
    super(0, "sin((atan(x)+log(1+x)))");
  }
}
