package irvine.oeis.a272;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A272405 Numbers n such that sum of the divisors of n is not of the form x^2 + y^2 + z^2 where x, y, z are integers.
 * @author Gregory Morse
 */
public class A272405 extends FilterSequence {

  /** Construct the sequence. */
  public A272405() {
    super(1, new A000027(), n -> {
      final Z s = Functions.SIGMA1.z(n);
      return s.shiftRight(s.getLowestSetBit() & -2).mod(8) == 7;
    });
  }
}
