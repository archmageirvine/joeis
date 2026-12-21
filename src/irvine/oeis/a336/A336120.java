package irvine.oeis.a336;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a122.A122111;
import irvine.oeis.a253.A253553;

/**
 * A336120 a(n) = A292383(A122111(n)).
 * @author Gregory Morse
 */
public class A336120 extends CachedSequence {

  /** Construct the sequence. */
  public A336120() {
    this(new A253553(), new A122111());
  }

  private A336120(final A253553 parent, final A122111 conjugate) {
    super(1, (self, n) -> n.isOne() ? Z.ZERO : self.a(parent.a(n)).multiply2().add(conjugate.a(n).mod(4) == 3 ? 1 : 0));
  }
}
