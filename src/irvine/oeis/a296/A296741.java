package irvine.oeis.a296;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A296741 Expansion of e.g.f. arcsin(x*sec(x)) (odd powers only).
 *
 * E.g.f.: arcsin(x*sec(x)), odd powers
 * @author Georg Fischer
 */
public class A296741 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A296741() {
    super(0, 1, 2, "asin((x*sec(x)))");
  }
}
