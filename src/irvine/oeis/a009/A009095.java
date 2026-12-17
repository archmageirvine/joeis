package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009095 Expansion of e.g.f. cos(tanh(x)/cos(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A009095 extends EgfSequence {

  /** Construct the sequence. */
  public A009095() {
    super(0, 2, "cos((tanh(x)/cos(x)))");
  }
}
