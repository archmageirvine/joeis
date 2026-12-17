package irvine.oeis.a296;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A296742 Expansion of e.g.f. arcsinh(x*sec(x)) (odd powers only).
 *
 * E.g.f.: arcsinh(x*sec(x)), odd powers
 * @author Georg Fischer
 */
public class A296742 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A296742() {
    super(0, 1, 2, "asinh((x*sec(x)))");
  }
}
