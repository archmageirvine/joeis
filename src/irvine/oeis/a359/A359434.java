package irvine.oeis.a359;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A359434 Numbers k &gt;= 1 such that k * phi(k) / (k + phi(k)) is an integer, where phi(k) = A000010(k).
 * @author Gregory Morse
 */
public class A359434 extends FilterSequence {

  /** Construct the sequence. */
  public A359434() {
    super(1, new A000027(), k -> {
      final Z phi = Functions.PHI.z(k);
      return k.multiply(phi).mod(k.add(phi)).isZero();
    });
  }
}
