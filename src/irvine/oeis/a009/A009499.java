package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009499 Expansion of e.g.f. = sin(tan(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009499 extends EgfSequence {

  /** Construct the sequence. */
  public A009499() {
    super(0, "sin(tan(log(1+x)))");
  }
}
