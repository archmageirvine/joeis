package irvine.oeis.a392;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A392870 Multiplicative inverse of n modulo the prime after its greatest prime factor.
 * @author Gregory Morse
 */
public class A392870 extends LambdaSequence {

  /** Construct the sequence. */
  public A392870() {
    super(1, n -> Z.valueOf(n).modInverse(A392865.modulus(Z.valueOf(n))));
  }
}
