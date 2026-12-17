package irvine.oeis.a214;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A214972 a(n) = a(floor(2*(n-1)/3)) + 1, where a(0) = 0.
 * @author Georg Fischer, Gregory Morse
 */
public class A214972 extends CachedSequence {

  /** Construct the sequence. */
  public A214972() {
    super(0, (self, n) -> n.isZero() ? Z.ZERO : self.a(n.subtract(1).multiply2().divide(3)).add(1));
  }
}
