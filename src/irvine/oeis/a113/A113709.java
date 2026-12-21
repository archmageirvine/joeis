package irvine.oeis.a113;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A113709 a(n) is the composite between p(n) and p(n+1), where p(n) is the n-th prime, which is divisible by (p(n+1)-p(n)).
 * @author Gregory Morse
 */
public class A113709 extends LambdaSequence {

  /** Construct the sequence. */
  public A113709() {
    super(2, n ->
      Functions.PRIME.z(Z.valueOf(n).add(1)).subtract(Functions.PRIME.z(n)
        .mod(Functions.PRIME.z(Z.valueOf(n).add(1)).subtract(Functions.PRIME.z(n)))));
  }
}
