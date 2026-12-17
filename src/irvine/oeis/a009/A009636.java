package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009636 Expansion of tan(log(1+log(1+x))).
 * @author Sean A. Irvine
 */
public class A009636 extends EgfSequence {

  /** Construct the sequence. */
  public A009636() {
    super(0, "tan(log(1+log(1+x)))");
  }
}
