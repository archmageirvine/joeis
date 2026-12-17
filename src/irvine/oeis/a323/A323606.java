package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A323606 Decimal expansion of 25146/15625.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A323606 extends FiniteSequence {

  /** Construct the sequence. */
  public A323606() {
    super(1, FINITE, Z.valueOf(25146).shiftLeft(6).toString().chars().map(c -> c - '0').toArray());
  }
}
