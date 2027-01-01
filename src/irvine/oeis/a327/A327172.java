package irvine.oeis.a327;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A327172 If there is a divisor d of n such that phi(d)*d = n, then a(n) = d, otherwise a(n) = 0.
 * @author Gregory Morse
 */
public class A327172 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A327172() {
    super(1, Z.ZERO, Z::max, (n, d) -> d.multiply(Functions.PHI.z(d)).equals(n) ? d : Z.ZERO);
  }
}
