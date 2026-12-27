package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A350631 a(n) is the smallest multiple of n that has at least twice as many divisors as n.
 * @author Gregory Morse
 */
public class A350631 extends LambdaSequence {

  /** Construct the sequence. */
  public A350631() {
    super(1, n -> {
      final long limit = 2 * Functions.SIGMA0.l(n);
      Z m = Z.valueOf(n);
      while (Functions.SIGMA0.l(m) < limit) {
        m = m.add(n);
      }
      return m;
    });
  }
}
