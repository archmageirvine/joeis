package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a252.A252463;

/**
 * A292941 a(1) = 0, a(2) = 1, and for n &gt; 2, a(n) = 2*a(A252463(n)) + [n == 1 (mod 6)].
 * @author Gregory Morse
 */
public class A292941 extends CachedSequence {

  /** Construct the sequence. */
  public A292941() {
    this(new A252463());
  }

  private A292941(final A252463 parent) {
    super(1, (self, n) -> n.compareTo(Z.TWO) <= 0 ? n.subtract(1) : self.a(parent.a(n)).multiply2().add(n.mod(6) == 1 ? 1 : 0));
  }
}
