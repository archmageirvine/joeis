package irvine.oeis.a347;

import irvine.oeis.gf.EgfSequence;

/**
 * A347016 Expansion of e.g.f. 1 / (1 + 4 * log(1 - x))^(1/4).
 *
 * E.g.f.: 1 / (1 + 4 * log(1 - x))^(1/4)
 * @author Georg Fischer
 */
public class A347016 extends EgfSequence {

  /** Construct the sequence. */
  public A347016() {
    super(0, "1/exp((log((1+(4*log((1-x)))))*(1/4)))");
  }
}
