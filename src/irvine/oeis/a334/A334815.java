package irvine.oeis.a334;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a103.A103826;

/**
 * A334815 Unitary arithmetic numbers k (A103826) such that usigma(k)/ud(k) is also a unitary arithmetic number, where ud(k) is the number of divisors of k (A034444) and usigma(k) is their sum (A034448).
 * @author Gregory Morse
 */
public class A334815 extends FilterSequence {

  /** Construct the sequence. */
  public A334815() {
    super(1, new A103826(), n -> {
      final Z m = Functions.USIGMA1.z(n).divide(Functions.USIGMA0.z(n));
      return Functions.USIGMA1.z(m).mod(Functions.USIGMA0.z(m)).isZero();
    });
  }
}
