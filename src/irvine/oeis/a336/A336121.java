package irvine.oeis.a336;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a122.A122111;
import irvine.oeis.a253.A253553;

/**
 * A336121 a(1) = 0, and for n &gt; 1, a(n) = [A122111(n) == 3 (mod 4)] + a(A253553(n)).
 * @author Gregory Morse
 */
public class A336121 extends CachedSequence {

  /** Construct the sequence. */
  public A336121() {
    this(new A253553(), new A122111());
  }

  private A336121(final A253553 parent, final A122111 conjugate) {
    super(1, (self, n) -> n.isOne() ? Z.ZERO : self.a(parent.a(n)).add(conjugate.a(n).mod(4) == 3 ? 1 : 0));
  }
}
