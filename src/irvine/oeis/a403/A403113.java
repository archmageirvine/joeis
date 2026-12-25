package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A403113 a(n) is the number of permutations (x_1,x_2,...,x_{2n}) of the set {1,2,...,2n}, n &gt; 0 such that |x_i - x_{i+1}| = n for at least one i in {1,2,...,2n-1}. Such a sequence is said to have property P.
 * @author Gregory Morse
 */
public class A403113 extends LambdaSequence {

  /** Construct the sequence. */
  public A403113() {
    super(1, n -> Functions.FACTORIAL.z(2 * n).subtract(Integers.SINGLETON.sum(0, n,
      k -> Binomial.binomial(n, k).multiply(Functions.FACTORIAL.z(2 * n - k)).multiply(Z.valueOf(-2).pow(k)))));
  }
}
