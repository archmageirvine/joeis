package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A305417 Permutation of natural numbers: a(0) = 1, a(2n) = A305421(a(n)), a(2n+1) = 2*a(n).
 * @author Gregory Morse
 */
public class A305417 extends CachedSequence {

  /** Construct the sequence. */
  public A305417() {
    super(0, (self, n) -> n.isZero() ? Z.ONE
      : (n.isOdd() ? self.a(n.divide2()).multiply2() : A305421.up(self.a(n.divide2()))));
  }
}
