package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367886 Expansion of e.g.f. 1/(1 - x * (exp(3*x) - 1)).
 * @author Georg Fischer
 */
public class A367886 extends EgfSequence {

  /** Construct the sequence. */
  public A367886() {
    super(0, "1/(1-(x*(exp((3*x))-1)))");
  }
}
