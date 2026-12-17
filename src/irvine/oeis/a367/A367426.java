package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367426 Expansion of e.g.f. 1 / (1 + log(1 - 4*x))^(1/4).
 * @author Georg Fischer
 */
public class A367426 extends EgfSequence {

  /** Construct the sequence. */
  public A367426() {
    super(0, "1/exp((log((1+log((1-(4*x)))))*(1/(4*x^0))))");
  }
}
