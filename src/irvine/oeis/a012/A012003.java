package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012003 E.g.f. cos(log(cos(x))), even powers only.
 * @author Sean A. Irvine
 */
public class A012003 extends EgfSequence {

  /** Construct the sequence. */
  public A012003() {
    super(0, 2, "cos(log(cos(x)))");
  }
}
