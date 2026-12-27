package irvine.oeis.a147;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A147514 Least number m, written in base 10, such that m/2 is obtained merely by shifting the leftmost digit of m to the right end, and 2m by shifting the rightmost digit of m to the left end, digits defined in base n.
 * @author Gregory Morse
 */
public class A147514 extends LambdaSequence {

  // For length d, (2b-1)m = r(b^d-1), where r is the final digit
  // and twice the first digit. Take the least even multiplier making
  // the quotient integral, provided it is a valid digit.
  private static Z least(final long b) {
    final Z denominator = Z.valueOf(b).multiply2().subtract(1);
    for (Z power = Z.valueOf(b); ; power = power.multiply(b)) {
      final Z t = power.subtract(1);
      final Z g = t.gcd(denominator);
      if (denominator.divide(g).multiply2().compareTo(b) < 0) {
        return t.divide(g).multiply2();
      }
    }
  }

  /** Construct the sequence. */
  public A147514() {
    super(3, A147514::least);
  }
}
