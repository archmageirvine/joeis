package irvine.oeis.a191;

import irvine.oeis.gf.EgfSequence;

/**
 * A191365 Expansion of e.g.f. (1/(1-x))^exp(x).
 *
 * E.g.f.: (1/(1-x))^exp(x)
 * @author Georg Fischer
 */
public class A191365 extends EgfSequence {

  /** Construct the sequence. */
  public A191365() {
    super(0, "exp((log((1/(1-x)))*exp(x)))");
  }
}
