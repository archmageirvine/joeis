package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009275 Expansion of exp(tanh(x)/cosh(x)).
 * @author Sean A. Irvine
 */
public class A009275 extends EgfSequence {

  /** Construct the sequence. */
  public A009275() {
    super(0, "exp((tanh(x)/cosh(x)))");
  }
}
