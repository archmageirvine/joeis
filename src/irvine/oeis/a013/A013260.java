package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013260 Expansion of e.g.f. tan(log(x+1) - sinh(x)).
 * @author Sean A. Irvine
 */
public class A013260 extends EgfSequence {

  /** Construct the sequence. */
  public A013260() {
    super(0, "tan((log(1+x)-sinh(x)))");
  }
}
