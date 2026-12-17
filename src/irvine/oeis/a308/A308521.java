package irvine.oeis.a308;

import irvine.oeis.gf.EgfSequence;

/**
 * A308521 Expansion of e.g.f. (sec(x) + tan(x))/(1 - 2*x).
 *
 * E.g.f.: (sec(x) + tan(x))/(1 - 2*x)
 * @author Georg Fischer
 */
public class A308521 extends EgfSequence {

  /** Construct the sequence. */
  public A308521() {
    super(0, "(sec(x)+tan(x))/(1-(2*x))");
  }
}
