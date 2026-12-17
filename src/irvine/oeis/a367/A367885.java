package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367885 Expansion of e.g.f. 1/(1 - x * (exp(2*x) - 1)).
 * @author Georg Fischer
 */
public class A367885 extends EgfSequence {

  /** Construct the sequence. */
  public A367885() {
    super(0, "1/(1-(x*(exp((2*x))-1)))");
  }
}
