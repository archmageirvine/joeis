package irvine.oeis.a191;

import irvine.oeis.gf.EgfSequence;

/**
 * A191499 E.g.f. sqrt(1+tan(2*x)).
 *
 * E.g.f.: sqrt(1+tan(2*x))
 * @author Georg Fischer
 */
public class A191499 extends EgfSequence {

  /** Construct the sequence. */
  public A191499() {
    super(0, "sqrt((1+tan((2*x))))");
  }
}
