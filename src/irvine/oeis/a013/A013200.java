package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013200 Expansion of e.g.f. log(sec(x)+arctanh(x)).
 * @author Sean A. Irvine
 */
public class A013200 extends EgfSequence {

  /** Construct the sequence. */
  public A013200() {
    super(0, "log((sec(x)+atanh(x)))");
  }
}
