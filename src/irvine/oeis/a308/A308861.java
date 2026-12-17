package irvine.oeis.a308;

import irvine.oeis.gf.EgfSequence;

/**
 * A308861 Expansion of e.g.f. 1/(1 - x*(1 + x)*exp(x)).
 *
 * E.g.f.: 1/(1 - x*(1 + x)*exp(x))
 * @author Georg Fischer
 */
public class A308861 extends EgfSequence {

  /** Construct the sequence. */
  public A308861() {
    super(0, "1/(1-((x*(1+x))*exp(x)))");
  }
}
