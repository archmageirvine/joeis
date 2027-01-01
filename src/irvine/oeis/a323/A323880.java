package irvine.oeis.a323;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A323880 Number of divisors d &gt; 1 of n such that A003415(d) divides n, where A003415 gives the arithmetic derivative of n.
 * @author Gregory Morse
 */
public class A323880 extends LambdaSequence {

  /** Construct the sequence. */
  public A323880() {
    super(1, n -> {
      long count = 0;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!d.isOne() && Z.valueOf(n).mod(Functions.ARD.z(d)).isZero()) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
