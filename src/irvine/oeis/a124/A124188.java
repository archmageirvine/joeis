package irvine.oeis.a124;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A124188 Number of 3-good permutations on {1,2,...,n}, i.e., permutations that contain each of the six patterns {123, 132, 213, 231, 312, 321} as a subsequence.
 * @author Gregory Morse
 */
public class A124188 extends LambdaSequence {

  /** Construct the sequence. */
  public A124188() {
    super(1, n -> {
      final Q value = (Z.valueOf(n).compareTo(Z.valueOf(5)) < 0) ? new Q(Z.valueOf(0)) : new Q(Functions.FACTORIAL.z(n))
        .subtract(new Q(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n), Z.valueOf(n)).multiply(6),
        Z.valueOf(n).add(1))).add(Z.ONE.shiftLeft(n).multiply(5)).add(Functions.BINOMIAL.z(Z.valueOf(n),
        Z.valueOf(2)).multiply(4)).subtract(Z.valueOf(14).multiply(n))
        .subtract(Functions.FIBONACCI.z(Z.valueOf(n).add(1)).multiply(2)).add(20);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
