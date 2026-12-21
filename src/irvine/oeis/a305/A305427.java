package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A305427 Permutation of natural numbers: a(0) = 1, a(1) = 2, a(2n) = 2*a(n), a(2n+1) = A305421(a(n)).
 * @author Gregory Morse
 */
public class A305427 extends CachedSequence {

  /** Construct the sequence. */
  public A305427() {
    super(0, (self, n) -> n.compareTo(Z.ONE) <= 0 ? n.add(1)
      : (n.isOdd() ? A305421.up(self.a(n.divide2())) : self.a(n.divide2()).multiply2()));
  }
}
