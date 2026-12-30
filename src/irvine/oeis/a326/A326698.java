package irvine.oeis.a326;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A326698 a(n) is the product of divisors d of n such that sigma(d) divides n.
 * @author Gregory Morse
 */
public class A326698 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A326698() {
    super(1, Z.ONE, Z::multiply, (n, d) -> n.mod(Functions.SIGMA1.z(d)).isZero() ? d : Z.ONE);
  }
}
