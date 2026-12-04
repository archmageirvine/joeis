package irvine.oeis.a358;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.function.PrimorialDigitArithmetic;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A358235 Number of ways n' (the arithmetic derivative of n) can be formed as a sum (x * y') + (x' * y) from two factors x and y of n, with x &lt;= y, so that the said sum does not involve any carries when the addition is done in the primorial base.
 * @author Gregory Morse
 */
public class A358235 extends LambdaSequence {

  /** Construct the sequence. */
  public A358235() {
    super(1, n -> Z.valueOf(count(Z.valueOf(n))));
  }

  /**
   * Count factor pairs x*y=n for which the two derivative summands add without carries.
   * @param n positive integer
   * @return count of unordered factor pairs
   */
  public static long count(final Z n) {
    long count = 0;
    for (final Z x : Jaguar.factor(n).divisors()) {
      final Z y = n.divide(x);
      if (x.compareTo(y) <= 0
          && PrimorialDigitArithmetic.carryFree(x.multiply(Functions.ARD.z(y)), y.multiply(Functions.ARD.z(x)))) {
        ++count;
      }
    }
    return count;
  }
}
