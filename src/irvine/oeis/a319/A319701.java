package irvine.oeis.a319;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319701 Filter sequence for sequences that are constant for all odd terms &gt;= 3.
 * @author Gregory Morse
 */
public class A319701 extends LambdaSequence {

  /** Construct the sequence. */
  public A319701() {
    super(1, n -> {
      final Q value = (Z.valueOf(n).compareTo(Z.TWO) <= 0) ? new Q(Z.valueOf(n)) : (!Z.valueOf(n)
        .mod(Z.TWO).isZero() ? new Q(Z.THREE) : new Q(Z.TWO).add(new Q(n, 2)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
