package irvine.oeis.a318;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318734 a(n) = Sum_{k=1..n} (-1)^(k + 1) * d(2*k - 1), where d(k) is the number of divisors of k (A000005).
 * @author Gregory Morse
 */
public class A318734 extends LambdaSequence {

  /** Construct the sequence. */
  public A318734() {
    super(1, n ->
      Integers.SINGLETON.sum(1, n, k -> Z.valueOf(-1).pow(Z.valueOf(k).add(1))
        .multiply(Functions.SIGMA0.z(Z.TWO.multiply(k).subtract(1)))));
  }
}
