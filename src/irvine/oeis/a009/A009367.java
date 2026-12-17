package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009367 Expansion of e.g.f.: log(1+tan(tanh(x))).
 * @author Sean A. Irvine
 */
public class A009367 extends EgfSequence {

  /** Construct the sequence. */
  public A009367() {
    super(0, "log(1+tan(tanh(x)))");
  }
}
