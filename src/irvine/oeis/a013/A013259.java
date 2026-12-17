package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013259 Expansion of e.g.f. arcsin(log(x+1) - sinh(x)).
 * @author Sean A. Irvine
 */
public class A013259 extends EgfSequence {

  /** Construct the sequence. */
  public A013259() {
    super(0, "asin((log(1+x)-sinh(x)))");
  }
}
