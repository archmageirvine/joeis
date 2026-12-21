package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a305.A305422;

/**
 * A304529 a(1) = 0, a(2n) = n, a(2n+1) = a(A305422(2n+1)).
 * @author Gregory Morse
 */
public class A304529 extends CachedSequence {

  /** Construct the sequence. */
  public A304529() {
    super(1, (self, n) -> n.isOne() ? Z.ZERO
      : (n.isOdd() ? self.a(A305422.down(n)) : n.divide2()));
  }
}
