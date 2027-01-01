package irvine.oeis.a187;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A187824 a(n) is the largest m such that n is congruent to -1, 0 or 1 mod k for all k from 1 to m.
 * @author Gregory Morse
 */
public class A187824 extends LambdaSequence {

  /** Construct the sequence. */
  public A187824() {
    super(2, n -> {
      long k = 3;
      while (n % k <= 1 || n % k == k - 1) {
        ++k;
      }
      return Z.valueOf(k - 1);
    });
  }
}
