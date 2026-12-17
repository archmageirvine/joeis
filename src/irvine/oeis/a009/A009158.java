package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009158 Expansion of cosh(tan(tan(x))).
 * @author Sean A. Irvine
 */
public class A009158 extends EgfSequence {

  /** Construct the sequence. */
  public A009158() {
    super(0, 2, "cosh(tan(tan(x)))");
  }
}
