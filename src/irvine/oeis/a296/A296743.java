package irvine.oeis.a296;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A296743 Expansion of e.g.f. arctanh(x*sec(x)) (odd powers only).
 *
 * E.g.f.: arctanh(x*sec(x)), odd powers
 * @author Georg Fischer
 */
public class A296743 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A296743() {
    super(0, 1, 2, "atanh((x*sec(x)))");
  }
}
