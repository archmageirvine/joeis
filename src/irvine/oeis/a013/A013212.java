package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013212 Expansion of e.g.f. tan(log(x+1) - sin(x)).
 * @author Sean A. Irvine
 */
public class A013212 extends EgfSequence {

  /** Construct the sequence. */
  public A013212() {
    super(0, "tan((log(1+x)-sin(x)))");
  }
}
