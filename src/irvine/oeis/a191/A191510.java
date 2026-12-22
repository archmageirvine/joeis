package irvine.oeis.a191;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A191510 Product of terms in n-th row of A132818.
 * @author Gregory Morse
 */
public class A191510 extends LambdaSequence {

  /** Construct the sequence. */
  public A191510() {
    super(1, n -> {
      final Q value = Rationals.SINGLETON.product(1, n, j -> Rationals.SINGLETON.product(2, j, k -> new Q(Z.valueOf(k)
        .add(1), Z.valueOf(k).subtract(1)).pow(k)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
