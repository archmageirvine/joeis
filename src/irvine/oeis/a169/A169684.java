package irvine.oeis.a169;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A169684 Decimal expansion of 2^107 - 1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A169684 extends FiniteSequence {

  /** Construct the sequence. */
  public A169684() {
    super(33, FINITE, Z.ONE.shiftLeft(107).subtract(1).toString().chars().map(c -> c - '0').toArray());
  }
}
