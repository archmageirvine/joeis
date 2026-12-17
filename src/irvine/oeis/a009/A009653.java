package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009653 Expansion of tan(log(1+x)/cosh(x)).
 * @author Sean A. Irvine
 */
public class A009653 extends EgfSequence {

  /** Construct the sequence. */
  public A009653() {
    super(0, "tan((log(1+x)/cosh(x)))");
  }
}
