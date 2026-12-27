package irvine.oeis.a135;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A135974 a(n) = the smallest integer m &gt; n such that d(m) &gt; d(n), where d(n) = number of divisors of n.
 * @author Gregory Morse
 */
public class A135974 extends LambdaSequence {

  /** Construct the sequence. */
  public A135974() {
    super(1, n -> {
      final long t = Functions.SIGMA0.l(n);
      long k = n;
      while (Functions.SIGMA0.l(++k) <= t) {
        // Continue.
      }
      return Z.valueOf(k);
    });
  }
}
