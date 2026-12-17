package irvine.oeis.a300;

import irvine.oeis.gf.EgfSequence;

/**
 * A300910 Expansion of e.g.f. 1/(1 - x)^(x/(1 - x)^2).
 *
 * E.g.f.: 1/(1 - x)^(x/(1 - x)^2)
 * @author Georg Fischer
 */
public class A300910 extends EgfSequence {

  /** Construct the sequence. */
  public A300910() {
    super(0, "1/exp((log((1-x))*(x/((1-x)^2))))");
  }
}
