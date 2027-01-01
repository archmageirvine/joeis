package irvine.oeis.a338;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A338172 a(n) is the product of those divisors d of n such that tau(d) divides sigma(d).
 * @author Gregory Morse
 */
public class A338172 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A338172() {
    super(1, Z.ONE, Z::multiply, (n, d) -> Functions.SIGMA1.z(d).mod(Functions.SIGMA0.z(d)).isZero() ? d : Z.ONE);
  }
}
