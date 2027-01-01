package irvine.oeis.a058;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A058889 Arrange binary trees in natural sequential order (see examples); sequence gives numbers of leaves (occurrences of x).
 * @author Gregory Morse
 */
public class A058889 extends CachedSequence {

  /** Construct the sequence. */
  public A058889() {
    super(1, Long.class, (self, n) -> {
      if (n == 1) {
        return Z.ONE;
      }
      // Group ordered pairs of subtrees by their larger index.
      // Each smaller partner occurs twice, then the diagonal once.
      final long k = Functions.SQRT.l(n - 2);
      return self.a(k + 1).add(self.a((n - 2 - k * k) / 2 + 1));
    });
  }
}
