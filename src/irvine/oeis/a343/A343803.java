package irvine.oeis.a343;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A343803 a(n) = Sum_{k=1..n} k * (number of divisors of n &lt;= k).
 * @author Gregory Morse
 */
public class A343803 extends LambdaSequence {

  /** Construct the sequence. */
  public A343803() {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      return Z.valueOf(n).multiply(n + 1).multiply(fs.sigma0()).subtract(fs.sigma(2)).add(fs.sigma()).divide2();
    });
  }
}
