package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A134097 a(n) = 2^[n(n+1) - A000120(n)] * [x^n] 1/(1-x)^(1/2^n) for n&gt;=0, where A000120(n) = number of 1's in binary expansion of n.
 * @author Gregory Morse
 */
public class A134097 extends LambdaSequence {

  /** Construct the sequence. */
  public A134097() {
    super(0, n -> {
      Z prod = Z.ONE;
      for (long k = 1; k < n; ++k) {
        prod = prod.multiply(Z.valueOf(k).shiftLeft(n).add(1));
      }
      return prod.divide(Functions.FACTORIAL.z(n).shiftRight(n - Long.bitCount(n)));
    });
  }
}
