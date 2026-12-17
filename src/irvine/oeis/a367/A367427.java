package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367427 Expansion of e.g.f. 1 / (1 + log(1 - 4*x))^(3/4).
 * @author Georg Fischer
 */
public class A367427 extends EgfSequence {

  /** Construct the sequence. */
  public A367427() {
    super(0, "1/exp((log((1+log((1-(4*x)))))*((3*x^0)/(4*x^0))))");
  }
}
