package irvine.oeis.a333;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A333848 a(n) gives the sum of the odd numbers of the smallest nonnegative reduced residue system modulo 2*n + 1, for n &gt;= 0.
 * @author Gregory Morse
 */
public class A333848 extends LambdaSequence {

  /** Construct the sequence. */
  public A333848() {
    super(0, n -> {
      final long m = 2 * n + 1;
      Z sum = Z.ZERO;
      // The odd multiples of d below m sum to d * floor(m/(2d))^2.
      for (final Z d : Jaguar.factor(m).divisors()) {
        sum = sum.add(d.multiply(Functions.MOBIUS.i(d)).multiply(Z.valueOf(m / d.longValueExact() / 2).square()));
      }
      return sum;
    });
  }
}
