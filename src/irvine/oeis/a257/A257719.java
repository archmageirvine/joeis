package irvine.oeis.a257;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A257719 Up-down reversals: nondeficient n with deficient sum of proper divisors of n.
 * @author Gregory Morse
 */
public class A257719 extends FilterSequence {

  /** Construct the sequence. */
  public A257719() {
    super(1, new A000027(), n -> {
      final Z s = Functions.SIGMA1.z(n).subtract(n);
      return s.signum() > 0 && s.compareTo(n) >= 0 && Functions.SIGMA1.z(s).compareTo(s.multiply2()) < 0;
    });
  }
}
