package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A130632 Number of natural numbers between d(n) and d(n+1), where d(n) denotes the number of divisors of n.
 * @author Gregory Morse
 */
public class A130632 extends LambdaSequence {

  /** Construct the sequence. */
  public A130632() {
    super(1, n ->
      Z.ZERO.max(Functions.SIGMA0.z(Z.valueOf(n).add(1)).subtract(Functions.SIGMA0.z(n)).abs()
        .subtract(1)));
  }
}
