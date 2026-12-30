package irvine.oeis.a138;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A138223 a(n) = the nearest divisor of n to the number of positive divisors of n. In case of tie, round up.
 * @author Gregory Morse
 */
public class A138223 extends LambdaSequence {

  /** Construct the sequence. */
  public A138223() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      Z best = Z.ONE;
      for (final Z t : d) {
        if (t.subtract(d.length).abs().compareTo(best.subtract(d.length).abs()) <= 0) {
          best = t;
        }
      }
      return best;
    });
  }
}
