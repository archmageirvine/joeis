package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A305418 Permutation of nonnegative integers: a(1) = 0, a(2n) = 1 + 2*a(n), a(2n+1) = 2*a(A305422(2n+1)).
 * @author Gregory Morse
 */
public class A305418 extends CachedSequence {

  /** Construct the sequence. */
  public A305418() {
    super(1, (self, n) -> n.isOne() ? Z.ZERO
      : (n.isOdd() ? self.a(A305422.down(n)).multiply2() : self.a(n.divide2()).multiply2().add(1)));
  }
}
