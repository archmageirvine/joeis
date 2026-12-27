package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A175432 a(n) = the greatest number k such that sigma(n) = m^k for any m &gt;= 1 (sigma = A000203).
 * @author Gregory Morse
 */
public class A175432 extends LambdaSequence {

  /** Construct the sequence. */
  public A175432() {
    super(1, n -> {
      final Z s = Functions.SIGMA1.z(n);
      return s.isOne() || s.isPower() == null ? Z.ONE : Z.valueOf(s.auxiliary());
    });
  }
}
