package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013430 Expansion of e.g.f. exp(arcsin(x)-arctanh(x)).
 * @author Sean A. Irvine
 */
public class A013430 extends EgfSequence {

  /** Construct the sequence. */
  public A013430() {
    super(0, "exp((asin(x)-atanh(x)))");
  }
}
