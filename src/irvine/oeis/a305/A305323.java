package irvine.oeis.a305;

import irvine.oeis.gf.EgfSequence;

/**
 * A305323 Expansion of e.g.f. 1/(1 + log(1 + log(1 - x))).
 *
 * E.g.f.: 1/(1 + log(1 + log(1 - x)))
 * @author Georg Fischer
 */
public class A305323 extends EgfSequence {

  /** Construct the sequence. */
  public A305323() {
    super(0, "1/(1+log((1+log((1-x)))))");
  }
}
