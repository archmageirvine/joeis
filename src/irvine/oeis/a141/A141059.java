package irvine.oeis.a141;

import irvine.math.z.InverseUnitary;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A141059 Number of numbers m such that n = 0 (mod usigma(m)), where usigma(m) is the sum of unitary divisors of m (A034448).
 * @author Gregory Morse
 */
public class A141059 extends LambdaSequence {

  /** Construct the sequence. */
  public A141059() {
    super(1, n -> Z.valueOf(InverseUnitary.sigma(Z.valueOf(n), true).size()));
  }
}
