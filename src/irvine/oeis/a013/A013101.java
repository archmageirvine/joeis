package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013101 Expansion of sec(arcsinh(x) + tan(x)) (coefficients of even powers only).
 * @author Sean A. Irvine
 */
public class A013101 extends EgfSequence {

  /** Construct the sequence. */
  public A013101() {
    super(0, 2, "sec((asinh(x)+tan(x)))");
  }
}
