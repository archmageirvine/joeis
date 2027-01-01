package irvine.oeis.a187;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A187086 Numbers n with property that sum of divisors of n except 1 and n is a positive square.
 * @author Gregory Morse
 */
public class A187086 extends FilterSequence {

  /** Construct the sequence. */
  public A187086() {
    super(1, new A000027(), n -> {
      final Z s = Functions.SIGMA1.z(n).subtract(n).subtract(1);
      return s.signum() > 0 && s.isSquare();
    });
  }
}
