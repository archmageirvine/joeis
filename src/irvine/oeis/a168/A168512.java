package irvine.oeis.a168;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A168512 Sum of divisors of n weighted by divisor multiplicity in n.
 * @author Gregory Morse
 */
public class A168512 extends LambdaSequence {

  /** Construct the sequence. */
  public A168512() {
    super(1, n -> {
      Z sum = Z.ONE;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!Z.ONE.equals(d)) {
          sum = sum.add(d.multiply(Functions.VALUATION.l(Z.valueOf(n), d)));
        }
      }
      return sum;
    });
  }
}
