package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A219014 Numerators in a product expansion for sqrt(2).
 * @author Georg Fischer
 */
public class A219014 extends CachedSequence {

  /** Construct the sequence. */
  public A219014() {
    super(0, Long.class, (self, n) -> {
      if (n == 0) {
        return Z.SIX;
      }
      final Z t = self.a(n - 1);
      return t.multiply(t.square().subtract(5).multiply(t.square()).add(5));
    });
  }
}
