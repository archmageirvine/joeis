package irvine.oeis.a089;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A089401 a(n) = m - A089398(2^m + n) for m&gt;=n.
 * @author Gregory Morse
 */
public class A089401 extends LambdaSequence {

  /** Construct the sequence. */
  public A089401() {
    super(1, n -> {
      final Q value = new Q(n, 2).add(new Q(1, 2).multiply(Integers.SINGLETON.sum(1, n, k -> Z.valueOf(-1)
        .pow(new Q(Z.valueOf(n).subtract(k), Z.valueOf(2).pow(Z.valueOf(k).subtract(1))).floor()))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
