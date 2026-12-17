package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013222 Expansion of e.g.f. sin(log(x+1) - arcsin(x)).
 * @author Sean A. Irvine
 */
public class A013222 extends EgfSequence {

  /** Construct the sequence. */
  public A013222() {
    super(0, "sin((log(1+x)-asin(x)))");
  }
}
