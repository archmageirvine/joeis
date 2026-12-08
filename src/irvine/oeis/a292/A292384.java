package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a252.A252463;

/**
 * A292384 a(1) = 1; for n &gt; 1, a(n) = 4*a(A252463(n)) + (n mod 4).
 * @author Gregory Morse
 */
public class A292384 extends CachedSequence {

  /** Construct the sequence. */
  public A292384() {
    this(new A252463());
  }

  private A292384(final A252463 parent) {
    super(1, (self, n) -> n.isOne() ? Z.ONE : self.a(parent.a(n)).shiftLeft(2).add(n.mod(4)));
  }
}
