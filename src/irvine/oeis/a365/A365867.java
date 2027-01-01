package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.AdjacentFilterSequence;

/**
 * A365867 Numbers k such that k and k+1 are both divisible by the cube of their least prime factor.
 * @author Gregory Morse
 */
public class A365867 extends AdjacentFilterSequence {

  /** Construct the sequence. */
  public A365867() {
    super(1, new A000027().skip(), n -> {
      final Z p = Functions.LPF.z(n);
      return n.mod(p.pow(3)).isZero();
    });
  }
}
