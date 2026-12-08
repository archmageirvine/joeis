package irvine.oeis.a285;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a252.A252463;

/**
 * A285728 a(1) = 0; for n &gt; 1, if n is even, then a(n) = A252463(A000265(n)), otherwise a(n) = a(A064989(n)).
 * @author Gregory Morse
 */
public class A285728 extends CachedSequence {

  /** Construct the sequence. */
  public A285728() {
    this(new A252463());
  }

  private A285728(final A252463 parent) {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ZERO;
      }
      return n.isEven() ? parent.a(n.shiftRight(n.getLowestSetBit())) : self.a(parent.a(n));
    });
  }
}
