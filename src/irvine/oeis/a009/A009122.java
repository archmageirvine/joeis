package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009122 Expansion of e.g.f. cosh(log(1+log(1+x))).
 * @author Sean A. Irvine
 */
public class A009122 extends EgfSequence {

  /** Construct the sequence. */
  public A009122() {
    super(0, "cosh(log(1+log(1+x)))");
  }
}
