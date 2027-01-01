package irvine.oeis.a395;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A395192 a(n) is the least k with the largest abundancy where k is a proper divisor of n.
 * @author Gregory Morse
 */
public class A395192 extends LambdaSequence {

  /** Construct the sequence. */
  public A395192() {
    super(2, n -> {
      Z best = Z.ONE;
      Z sigma = Z.ONE;
      for (final Z d : Jaguar.factor(n).divisorsSorted()) {
        if (d.longValueExact() < n) {
          final Z s = Functions.SIGMA1.z(d);
          if (s.multiply(best).compareTo(sigma.multiply(d)) > 0) {
            best = d;
            sigma = s;
          }
        }
      }
      return best;
    });
  }
}
