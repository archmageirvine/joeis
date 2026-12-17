package irvine.oeis.a169;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A169685 Decimal expansion of 2^521 - 1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A169685 extends FiniteSequence {

  /** Construct the sequence. */
  public A169685() {
    super(157, FINITE, Z.ONE.shiftLeft(521).subtract(1).toString().chars().map(c -> c - '0').toArray());
  }
}
