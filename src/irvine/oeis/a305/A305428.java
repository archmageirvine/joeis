package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A305428 Permutation of nonnegative integers: a(1) = 0, a(2) = 1, a(2n) = 2*a(n), a(2n+1) = 1 + 2*a(A305422(2n+1)).
 * @author Gregory Morse
 */
public class A305428 extends CachedSequence {

  /** Construct the sequence. */
  public A305428() {
    super(1, (self, n) -> n.compareTo(Z.TWO) <= 0 ? n.subtract(1)
      : (n.isOdd() ? self.a(A305422.down(n)).multiply2().add(1) : self.a(n.divide2()).multiply2()));
  }
}
