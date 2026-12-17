package irvine.oeis.a235;

import irvine.oeis.gf.EgfSequence;

/**
 * A235134 Expansion of e.g.f. 1/(1 - sinh(2*x))^(1/2).
 *
 * E.g.f.: 1/(1 - sinh(2*x))^(1/2)
 * @author Georg Fischer
 */
public class A235134 extends EgfSequence {

  /** Construct the sequence. */
  public A235134() {
    super(0, "1/exp((log((1-sinh((2*x))))*(1/2)))");
  }
}
