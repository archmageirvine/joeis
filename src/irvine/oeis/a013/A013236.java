package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013236 Expansion of e.g.f. tan(log(x+1) - tan(x)).
 * @author Sean A. Irvine
 */
public class A013236 extends EgfSequence {

  /** Construct the sequence. */
  public A013236() {
    super(0, "tan((log(1+x)-tan(x)))");
  }
}
