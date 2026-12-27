package irvine.oeis.a090;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A090938 Least multiple of n == 1 (mod prime(n)).
 * @author Gregory Morse
 */
public class A090938 extends LambdaSequence {

  /** Construct the sequence. */
  public A090938() {
    super(1, n -> Z.valueOf(n).modInverse(Functions.PRIME.z(n)).multiply(n));
  }
}
