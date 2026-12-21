package irvine.oeis.a264;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A264010 Number of ways to write n as x^2 + y*(y+1) + z*(z+1)/2, where x, y and z are nonnegative integers such that y or y+1 is prime, and z or z+1 is prime.
 * @author Gregory Morse
 */
public class A264010 extends SumRepresentationSequence {

  static Z triangular(final Z k) {
    // 1, 2, 3, 4, 5, 6, 7, 10, 11, ...: the pair for 3 shares 2 with the pair for 2.
    final Z p = Functions.PRIME.z(k.add(1).divide2().add(1));
    return Functions.TRIANGULAR.z(k.isZero() || k.isOdd() ? p.subtract(1) : p);
  }

  /** Construct the sequence. */
  public A264010() {
    super(1, Z::square, k -> triangular(k).multiply2(), A264010::triangular);
  }
}
