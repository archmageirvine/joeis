package irvine.oeis.a308;

import irvine.oeis.gf.EgfSequence;

/**
 * A308346 Expansion of e.g.f. 1/(1 - x)^log(1 - x).
 *
 * E.g.f.: 1/(1 - x)^log(1 - x)
 * @author Georg Fischer
 */
public class A308346 extends EgfSequence {

  /** Construct the sequence. */
  public A308346() {
    super(0, "1/exp((log((1-x))*log((1-x))))");
  }
}
