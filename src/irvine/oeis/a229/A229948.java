package irvine.oeis.a229;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A229948 Decimal expansion of 2187/2048, the Pythagorean apotome.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A229948 extends FiniteSequence {

  /** Construct the sequence. */
  public A229948() {
    super(1, FINITE, Z.valueOf(2187).multiply(Z.FIVE.pow(11)).toString().chars().map(c -> c - '0').toArray());
  }
}
