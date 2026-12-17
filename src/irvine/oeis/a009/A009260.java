package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009260 Expansion of exp(tanh(tan(x))).
 * @author Sean A. Irvine
 */
public class A009260 extends EgfSequence {

  /** Construct the sequence. */
  public A009260() {
    super(0, "exp(tanh(tan(x)))");
  }
}
