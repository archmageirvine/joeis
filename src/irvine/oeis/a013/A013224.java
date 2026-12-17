package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013224 Expansion of e.g.f. tan(log(x+1) - arcsin(x)).
 * @author Sean A. Irvine
 */
public class A013224 extends EgfSequence {

  /** Construct the sequence. */
  public A013224() {
    super(0, "tan((log(1+x)-asin(x)))");
  }
}
