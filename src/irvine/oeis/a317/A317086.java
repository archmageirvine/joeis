package irvine.oeis.a317;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A317086 Number of normal integer partitions of n whose sequence of multiplicities is a palindrome.
 * @author Gregory Morse
 */
public class A317086 extends LambdaSequence {

  /** Construct the sequence. */
  public A317086() {
    super(0, n -> {
      if (n == 0) {
        return Z.ONE;
      }
      Z sum = Z.ZERO;
      for (long h = 1; h * (2 * h - 1) <= n; ++h) {
        // With 2h-1 parts present the middle multiplicity absorbs the remainder.
        if (n % h == 0) {
          sum = sum.add(Binomial.binomial((n / h - 1) / 2, h - 1));
        }
        // With 2h parts present every mirrored pair has weight 2h+1.
        if (n % (2 * h + 1) == 0 && n / (2 * h + 1) >= h) {
          sum = sum.add(Binomial.binomial(n / (2 * h + 1) - 1, h - 1));
        }
      }
      return sum;
    });
  }
}
