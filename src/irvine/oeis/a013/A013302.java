package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013302 Expansion of e.g.f. cosh(log(x+1)-arctanh(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A013302 extends EgfSequence {

  /** Construct the sequence. */
  public A013302() {
    super(0, 2, "cosh((log(1+x)-atanh(x)))");
  }
}
