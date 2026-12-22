package irvine.oeis.a123;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A123668 Smallest pandigital palindrome in base n, with a(1) = 1.
 * @author Gregory Morse
 */
public class A123668 extends LambdaSequence {

  /** Construct the sequence. */
  public A123668() {
    super(1, n -> {
      final Q value = (Z.valueOf(n).compareTo(Z.valueOf(2)) > 0) ? new Q(new Q(Z.valueOf(n).pow(Z.valueOf(n).subtract(1))
        .subtract(1), Z.valueOf(n).subtract(1)).floor().pow(2).multiply(n)).add(new Q(Z.valueOf(n)
        .subtract(1)).multiply(new Q(Z.valueOf(n)).pow(Z.valueOf(2).multiply(n)
        .subtract(3).longValueExact()).subtract(1))) : new Q(Z.valueOf(4).multiply(n).subtract(3));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
