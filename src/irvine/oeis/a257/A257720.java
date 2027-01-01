package irvine.oeis.a257;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A257720 Down-up reversals: if n is deficient and s(n) is nondeficient, where s(n) is the sum of proper divisors of n.
 * @author Gregory Morse
 */
public class A257720 extends FilterSequence {

  /** Construct the sequence. */
  public A257720() {
    super(1, new A000027(), n -> {
      final Z s = Functions.SIGMA1.z(n).subtract(n);
      return s.signum() > 0 && s.compareTo(n) < 0 && Functions.SIGMA1.z(s).compareTo(s.multiply2()) >= 0;
    });
  }
}
