package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367423 Expansion of e.g.f. 1 / sqrt(1 + log(1 - 2*x)).
 * @author Georg Fischer
 */
public class A367423 extends EgfSequence {

  /** Construct the sequence. */
  public A367423() {
    super(0, "1/sqrt((1+log((1-(2*x)))))");
  }
}
