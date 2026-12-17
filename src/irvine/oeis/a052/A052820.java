package irvine.oeis.a052;

import irvine.oeis.gf.EgfSequence;

/**
 * A052820 Expansion of e.g.f. 1/(1 - x + log(1 - x)).
 * @author Sean A. Irvine
 */
public class A052820 extends EgfSequence {

  /** Construct the sequence. */
  public A052820() {
    super(0, "1/((1-x)+log((1-x)))");
  }
}
