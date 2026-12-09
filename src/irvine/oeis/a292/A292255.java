package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a252.A252463;

/**
 * A292255 a(1) = 0, and for n &gt; 1, a(n) = 2*a(A252463(n)) + [n == 1 (mod 2)]*[J(3|n) == -1], where J is the Jacobi-symbol.
 * Jacobi-symbol.
 * @author Gregory Morse
 */
public class A292255 extends CachedSequence {

  /** Construct the sequence. */
  public A292255() {
    this(new A252463());
  }

  private A292255(final A252463 parent) {
    super(1, (self, n) -> n.isOne() ? Z.ZERO : self.a(parent.a(n)).multiply2().add(n.isOdd() && Z.THREE.jacobi(n) == -1 ? 1 : 0));
  }
}
