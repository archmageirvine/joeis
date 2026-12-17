package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009173 Expansion of cosh(tanh(x)*tan(x)).
 * @author Sean A. Irvine
 */
public class A009173 extends EgfSequence {

  /** Construct the sequence. */
  public A009173() {
    super(0, 4, "cosh((tanh(x)*tan(x)))");
  }
}
