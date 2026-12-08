package irvine.oeis.a336;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a122.A122111;
import irvine.oeis.a253.A253553;

/**
 * A336123 a(1) = 0, a(2) = 1, and for n &gt; 2, a(n) = [A122111(n) == 1 (mod 4)] + a(A253553(n)).
 * @author Gregory Morse
 */
public class A336123 extends CachedSequence {

  /** Construct the sequence. */
  public A336123() {
    this(new A253553(), new A122111());
  }

  private A336123(final A253553 parent, final A122111 conjugate) {
    super(1, (self, n) -> n.compareTo(Z.TWO) <= 0 ? n.subtract(1) : self.a(parent.a(n)).add(conjugate.a(n).mod(4) == 1 ? 1 : 0));
  }
}
