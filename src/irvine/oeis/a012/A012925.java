package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012925 Expansion of e.g.f. sin(tan(x)+log(x+1)).
 * @author Sean A. Irvine
 */
public class A012925 extends EgfSequence {

  /** Construct the sequence. */
  public A012925() {
    super(0, "sin((tan(x)+log(1+x)))");
  }
}
