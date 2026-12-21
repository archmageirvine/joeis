package irvine.oeis.a336;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a122.A122111;
import irvine.oeis.a253.A253553;

/**
 * A336125 a(n) = A292385(A122111(n)).
 * @author Gregory Morse
 */
public class A336125 extends CachedSequence {

  /** Construct the sequence. */
  public A336125() {
    this(new A253553(), new A122111());
  }

  private A336125(final A253553 parent, final A122111 conjugate) {
    super(1, (self, n) -> n.compareTo(Z.TWO) <= 0 ? n.subtract(1) : self.a(parent.a(n)).multiply2().add(conjugate.a(n).mod(4) == 1 ? 1 : 0));
  }
}
