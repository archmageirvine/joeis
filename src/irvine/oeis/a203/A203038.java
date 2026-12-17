package irvine.oeis.a203;

import irvine.oeis.gf.EgfSequence;

/**
 * A203038 E.g.f.: 1 - (1-x)^(1/(1 + log(1-x))).
 *
 * E.g.f.: 1 - (1-x)^(1/(1 + log(1-x)))
 * @author Georg Fischer
 */
public class A203038 extends EgfSequence {

  /** Construct the sequence. */
  public A203038() {
    super(1, "1-exp((log((1-x))*(1/(1+log((1-x))))))");
  }
}
