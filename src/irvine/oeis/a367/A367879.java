package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367879 Expansion of e.g.f. 1/(1 + 3 * x * log(1-x)).
 * @author Georg Fischer
 */
public class A367879 extends EgfSequence {

  /** Construct the sequence. */
  public A367879() {
    super(0, "1/(1+((3*x)*log((1-x))))");
  }
}
