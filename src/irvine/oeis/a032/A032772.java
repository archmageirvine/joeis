package irvine.oeis.a032;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A032772 n(n+1)(n+2)...(n+5) / (n+(n+1)+(n+2)+...+(n+5)) is an integer.
 * @author Georg Fischer
 */
public class A032772 extends FiniteSequence {

  protected A032772(final int offset, final int length) {
    super(offset, FINITE, new Z[0]);
    // For even length r, d = 2k+r-1 divides the sum. Modulo d the
    // doubled factors are the signed odd numbers from 1-r to r-1.
    for (final Z d : Jaguar.factor(Functions.MULTIFACTORIAL.z(length - 1).square()).divisorsSorted()) {
      final Z k = d.subtract(length - 1).divide2();
      if (k.signum() >= 0) {
        Z product = Z.ONE;
        for (int j = 0; j < length; ++j) {
          product = product.multiply(k.add(j));
        }
        if (product.mod(d.multiply(length / 2)).isZero()) {
          add(k);
        }
      }
    }
  }

  /** Construct the sequence. */
  public A032772() {
    this(0, 6);
  }
}
