package irvine.oeis.a163;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A163407 Sum of semiprime divisors of n with repetition.
 * @author Gregory Morse
 */
public class A163407 extends LambdaSequence {

  /** Construct the sequence. */
  public A163407() {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      Z sum = Z.ZERO;
      Z squares = Z.ZERO;
      for (final Z p : fs.toZArray()) {
        final int e = fs.getExponent(p);
        sum = sum.add(p.multiply(e));
        squares = squares.add(p.square().multiply(e));
      }
      return sum.square().subtract(squares).divide2();
    });
  }
}
