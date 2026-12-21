package irvine.oeis.a131;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A131187 a(n) = the number of positive integers &lt; n that are neither a divisor of n nor a divisor of (n+1).
 * @author Gregory Morse
 */
public class A131187 extends LambdaSequence {

  /** Construct the sequence. */
  public A131187() {
    super(1, n ->
      Z.valueOf(n).add(2).subtract(Functions.SIGMA0.z(n)).subtract(Functions.SIGMA0.z(Z.valueOf(n)
        .add(1))));
  }
}
