package irvine.oeis.a145;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A145340 a(n) = the maximum of d(p(n)-1) and d(p(n)+1), where d(m) is the number of divisors of m and p(n) is the n-th prime.
 * @author Gregory Morse
 */
public class A145340 extends LambdaSequence {

  /** Construct the sequence. */
  public A145340() {
    super(1, n ->
      Functions.SIGMA.z(0, Functions.PRIME.z(n).subtract(1)).max(Functions.SIGMA.z(0,
        Functions.PRIME.z(n).add(1))));
  }
}
