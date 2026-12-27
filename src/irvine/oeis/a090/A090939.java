package irvine.oeis.a090;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A090939 Least multiple of n == -1 (mod prime(n)).
 * @author Gregory Morse
 */
public class A090939 extends LambdaSequence {

  /** Construct the sequence. */
  public A090939() {
    super(1, n -> {
      final Z p = Functions.PRIME.z(n);
      return p.subtract(Z.valueOf(n).modInverse(p)).multiply(n);
    });
  }
}
