package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013258 Expansion of e.g.f. sin(log(x+1)-sinh(x)).
 * @author Sean A. Irvine
 */
public class A013258 extends EgfSequence {

  /** Construct the sequence. */
  public A013258() {
    super(0, "sin((log(1+x)-sinh(x)))");
  }
}
