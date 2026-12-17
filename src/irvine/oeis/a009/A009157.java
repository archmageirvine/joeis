package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009157 Expansion of cosh(tan(sin(x))).
 * @author Sean A. Irvine
 */
public class A009157 extends EgfSequence {

  /** Construct the sequence. */
  public A009157() {
    super(0, 2, "cosh(tan(sin(x)))");
  }
}
