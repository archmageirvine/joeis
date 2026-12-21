package irvine.oeis.a344;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A344616 Alternating sum of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A344616 extends LambdaSequence {

  /** Construct the sequence. */
  public A344616() {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      Z sum = Z.ZERO;
      // Equal adjacent indices cancel in pairs.
      for (final Z p : fs.toZArray()) {
        if ((fs.getExponent(p) & 1) != 0) {
          sum = Functions.PRIME_PI.z(p).subtract(sum);
        }
      }
      return sum;
    });
  }
}
