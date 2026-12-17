package irvine.oeis.a307;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A307769 Decimal expansion of 2^(-149).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A307769 extends FiniteSequence {

  /** Construct the sequence. */
  public A307769() {
    super(-44, FINITE, Z.FIVE.pow(149).toString().chars().map(c -> c - '0').toArray());
  }
}
