package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367883 Expansion of e.g.f. 1/(1 + x * log(1-2*x)).
 * @author Georg Fischer
 */
public class A367883 extends EgfSequence {

  /** Construct the sequence. */
  public A367883() {
    super(0, "1/(1+(x*log((1-(2*x)))))");
  }
}
