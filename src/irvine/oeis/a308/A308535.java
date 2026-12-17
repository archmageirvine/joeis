package irvine.oeis.a308;

import irvine.oeis.gf.EgfSequence;

/**
 * A308535 Expansion of e.g.f. 1/(1 - x)^log(1 + x) (even powers only).
 *
 * E.g.f.: 1/(1 - x)^log(1 + x), even powers
 * @author Georg Fischer
 */
public class A308535 extends EgfSequence {

  /** Construct the sequence. */
  public A308535() {
    super(0, 2, "1/exp((log((1-x))*log((1+x))))");
  }
}
