package irvine.oeis.a014;

import irvine.oeis.gf.EgfSequence;

/**
 * A014775 Expansion of exp ( - x - (1/2)*x^2 - (1/6)*x^3).
 * @author Sean A. Irvine
 */
public class A014775 extends EgfSequence {

  /** Construct the sequence. */
  public A014775() {
    super(0, "exp(-x-x^2/2-x^3/6)");
  }
}
