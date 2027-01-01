package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.AdjacentFilterSequence;

/**
 * A365870 Numbers k such that k and k+1 both have an even exponent of least prime factor in their prime factorization.
 * @author Gregory Morse
 */
public class A365870 extends AdjacentFilterSequence {

  /** Construct the sequence. */
  public A365870() {
    super(1, new A000027().skip(), n -> {
      final Z p = Functions.LPF.z(n);
      return (Functions.VALUATION.i(n, p) & 1) == 0;
    });
  }
}
