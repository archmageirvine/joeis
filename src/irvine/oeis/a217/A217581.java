package irvine.oeis.a217;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A217581 Largest prime divisor of n &lt;= sqrt(n), 1 if n is prime or 1.
 * @author Gregory Morse
 */
public class A217581 extends LambdaSequence {

  /** Construct the sequence. */
  public A217581() {
    super(1, n -> {
      Z res = Z.ONE;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        if (p.longValue() > n / p.longValue()) {
          break;
        }
        res = p;
      }
      return res;
    });
  }
}
