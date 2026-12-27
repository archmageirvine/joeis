package irvine.oeis.a336;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A336876 a(n) is the least m such that A336826(n) = m*p(m) (where p(m) is the product of decimal digits of m).
 * @author Gregory Morse
 */
public class A336876 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A336876() {
    super(1, new A336826(), n -> {
      if (n.isZero()) {
        return Z.ZERO;
      }
      Z least = n;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (d.compareTo(least) < 0 && d.multiply(Functions.DIGIT_PRODUCT.z(d)).equals(n)) {
          least = d;
        }
      }
      return least;
    });
  }
}
