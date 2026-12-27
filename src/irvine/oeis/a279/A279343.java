package irvine.oeis.a279;

import irvine.oeis.a079.A079559;
import irvine.oeis.a256.A256992;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A279343 a(1) = 0, and for n &gt; 1, if A079559(n) = 0, a(n) = 1 + 2*a(A256992(n)), otherwise a(n) = 2*a(A256992(n)).
 * @author Gregory Morse
 */
public class A279343 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A279343() {
    super(1, (self, n) -> self.a(self.s(1).intValueExact()).multiply2().add(self.s(0).isZero() ? 1 : 0), "0", new A079559(), new A256992());
  }
}
