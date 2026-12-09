package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a252.A252463;

/**
 * A353417 a(n) = A113415(A252463(n)), where A113415 is the arithmetic mean between the number of odd divisors and their sum, and A252463 is the hybrid shift.
 * their sum, and A252463 is the hybrid shift.
 * @author Gregory Morse
 */
public class A353417 extends CachedSequence {

  /** Construct the sequence. */
  public A353417() {
    this(new A252463());
  }

  private A353417(final A252463 parent) {
    super(1, n -> {
      final Z value = parent.a(n);
      final Z odd = value.shiftRight(value.getLowestSetBit());
      return Functions.SIGMA1.z(odd).add(Functions.SIGMA0.z(odd)).divide2();
    });
  }
}
