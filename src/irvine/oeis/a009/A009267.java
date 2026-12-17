package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009267 Expansion of exp(tanh(x)*cos(x)).
 * @author Sean A. Irvine
 */
public class A009267 extends EgfSequence {

  /** Construct the sequence. */
  public A009267() {
    super(0, "exp((tanh(x)*cos(x)))");
  }
}
