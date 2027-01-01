package irvine.oeis.a385;

import java.util.function.IntUnaryOperator;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A385196 The number of integers k from 1 to n such that the greatest divisor of k that is a unitary divisor of n is a prime number.
 * @author Gregory Morse
 */
public class A385196 extends LambdaSequence {

  // For a full prime power q dividing n, exactly uphi(n)/(q-1) choices of k
  // have q as their largest divisor that is unitary in n.
  protected A385196(final boolean includeOne, final IntUnaryOperator weight) {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      final Z phi = fs.unitaryPhi();
      Z sum = includeOne ? phi : Z.ZERO;
      for (final Z p : fs.toZArray()) {
        final int e = fs.getExponent(p);
        sum = sum.add(phi.divide(p.pow(e).subtract(1)).multiply(weight.applyAsInt(e)));
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A385196() {
    this(false, e -> e == 1 ? 1 : 0);
  }
}
