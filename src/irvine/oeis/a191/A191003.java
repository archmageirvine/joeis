package irvine.oeis.a191;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A191003 E.g.f. arctan(x/cos(x)) (odd powers only).
 *
 * E.g.f.: arctan(x/cos(x)), odd powers
 * @author Georg Fischer
 */
public class A191003 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A191003() {
    super(0, 1, 2, "atan((x/cos(x)))");
  }
}
