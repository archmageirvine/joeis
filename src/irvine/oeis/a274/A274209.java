package irvine.oeis.a274;

import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A274209 Decimal expansion of the reciprocal of the constant in A274192; see Comments.
 * @author Gregory Morse
 */
public class A274209 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A274209() {
    super(0, A274192.radius(2));
  }
}
