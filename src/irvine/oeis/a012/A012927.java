package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012927 Expansion of e.g.f. tan(tan(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A012927 extends EgfSequence {

  /** Construct the sequence. */
  public A012927() {
    super(0, "tan((tan(x)+log(1+x)))");
  }
}
