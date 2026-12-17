package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367424 Expansion of e.g.f. 1 / (1 + log(1 - 3*x))^(1/3).
 * @author Georg Fischer
 */
public class A367424 extends EgfSequence {

  /** Construct the sequence. */
  public A367424() {
    super(0, "1/exp((log((1+log((1-(3*x)))))*(1/(3*x^0))))");
  }
}
