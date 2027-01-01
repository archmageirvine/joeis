package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.AdjacentFilterSequence;

/**
 * A365864 Numbers k such that k and k+1 are both divisible by the square of their least prime factor.
 * @author Gregory Morse
 */
public class A365864 extends AdjacentFilterSequence {

  /** Construct the sequence. */
  public A365864() {
    super(1, new A000027().skip(), n -> {
      final Z p = Functions.LPF.z(n);
      return n.mod(p.pow(2)).isZero();
    });
  }
}
