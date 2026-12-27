package irvine.oeis.a161;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A161700 a(n) is the sum of the elements on the antidiagonal of the difference table of the divisors of n.
 * @author Gregory Morse
 */
public class A161700 extends LambdaSequence {

  protected A161700(final boolean last) {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      Z s = Z.ZERO;
      for (int len = d.length; len > 0; --len) {
        s = s.add(d[last ? len - 1 : 0]);
        for (int k = 1; k < len; ++k) {
          d[k - 1] = d[k].subtract(d[k - 1]);
        }
      }
      return s;
    });
  }

  /** Construct the sequence. */
  public A161700() {
    this(true);
  }
}
