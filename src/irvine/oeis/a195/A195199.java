package irvine.oeis.a195;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A195199 Smallest multiple of n with more than twice as many divisors as n.
 * @author Gregory Morse
 */
public class A195199 extends LambdaSequence {

  /** Construct the sequence. */
  public A195199() {
    super(1, n -> {
      final long limit = 2 * Functions.SIGMA0.l(n);
      Z m = Z.valueOf(n);
      while (Functions.SIGMA0.l(m) <= limit) {
        m = m.add(n);
      }
      return m;
    });
  }
}
