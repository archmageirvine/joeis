package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A107269 Diagonal sums of A107267, viewed as a number triangle.
 * @author Gregory Morse
 */
public class A107269 extends LambdaSequence {

  /** Construct the sequence. */
  public A107269() {
    super(0, n -> Integers.SINGLETON.sum(0, n / 2, k -> {
      final long m = n - 2 * k;
      return Integers.SINGLETON.sum(0, m / 2, j -> Binomial.binomial(m, 2L * j).multiply(Functions.CATALAN.z(j)).multiply(Z.valueOf(k).pow(m - j)));
    }));
  }
}
