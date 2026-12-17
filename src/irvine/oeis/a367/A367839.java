package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367839 Expansion of e.g.f. 1/(2 + x - exp(3*x)).
 * @author Georg Fischer
 */
public class A367839 extends EgfSequence {

  /** Construct the sequence. */
  public A367839() {
    super(0, "1/(((2*x^0)+x)-exp((3*x)))");
  }
}
