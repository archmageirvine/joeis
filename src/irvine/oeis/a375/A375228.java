package irvine.oeis.a375;

import irvine.math.z.InverseUnitary;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A375228 a(n) is the largest number k such that usigma(k) divides n where usigma(k) is the sum of unitary divisors of k (A034448).
 * @author Gregory Morse
 */
public class A375228 extends LambdaSequence {

  /** Construct the sequence. */
  public A375228() {
    super(1, n -> InverseUnitary.sigma(Z.valueOf(n), true).last());
  }
}
