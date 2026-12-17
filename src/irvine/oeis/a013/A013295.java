package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013295 E.g.f.: -arcsin(log(x+1)-arctanh(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A013295 extends EgfSequence {

  /** Construct the sequence. */
  public A013295() {
    super(0, 2, "asin(atanh(x)-log(1+x))");
  }
}
