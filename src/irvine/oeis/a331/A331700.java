package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A331700 Binary XOR of squares of divisors of n.
 * @author Gregory Morse
 */
public class A331700 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A331700() {
    super(1, Z.ZERO, Z::xor, (n, d) -> d.square());
  }
}
