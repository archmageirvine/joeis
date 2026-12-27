package irvine.oeis.a178;

import java.util.function.BinaryOperator;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A178645 a(n) = sum of divisors d of n such that d^k is not equal to n for any k &gt;= 1.
 * @author Gregory Morse
 */
public class A178645 extends LambdaSequence {

  protected A178645(final Z initial, final BinaryOperator<Z> op) {
    super(1, n -> {
      Z v = initial;
      for (final Z d : Jaguar.factor(n).divisors()) {
        final long k = d.longValueExact();
        long m = n;
        while (k > 1 && m % k == 0) {
          m /= k;
        }
        if (m != 1) {
          v = op.apply(v, d);
        }
      }
      return v;
    });
  }

  /** Construct the sequence. */
  public A178645() {
    this(Z.ZERO, Z::add);
  }
}
