package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A325471 a(n) is the product of divisors d of n such that d divides sigma(d).
 * @author Gregory Morse
 */
public class A325471 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A325471() {
    super(1, Z.ONE, Z::multiply, (n, d) -> Functions.SIGMA1.z(d).mod(d).isZero() ? d : Z.ONE);
  }
}
