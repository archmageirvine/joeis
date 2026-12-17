package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367489 Expansion of e.g.f. -x * log(3 - 2*exp(x)).
 * @author Georg Fischer
 */
public class A367489 extends EgfSequence {

  /** Construct the sequence. */
  public A367489() {
    super(0, "0-(x*log((3-(2*exp(x)))))");
  }
}
