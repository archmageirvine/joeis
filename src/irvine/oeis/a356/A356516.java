package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A356516 a(n) is the least k such that A356515(k) = n.
 * @author Georg Fischer
 */
public class A356516 extends LambdaSequence {

  /** Construct the sequence. */
  public A356516() {
    super(0, n -> {
      Z v = Z.valueOf(n);
      for (long base = n; base >= 2; --base) {
        v = A356517.least(base, v);
      }
      return v;
    });
  }
}
