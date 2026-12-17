package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009637 Expansion of e.g.f.: tan(log(1+sin(x))).
 * @author Sean A. Irvine
 */
public class A009637 extends EgfSequence {

  /** Construct the sequence. */
  public A009637() {
    super(0, "tan(log(1+sin(x)))");
  }
}
