package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009094 Expansion of e.g.f. cos(tanh(x)*tan(x)) (only powers that are multiples of 4).
 * @author Sean A. Irvine
 */
public class A009094 extends EgfSequence {

  /** Construct the sequence. */
  public A009094() {
    super(0, 4, "cos((tanh(x)*tan(x)))");
  }
}
