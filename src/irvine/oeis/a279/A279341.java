package irvine.oeis.a279;

import irvine.oeis.a079.A079559;
import irvine.oeis.a256.A256992;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A279341 a(1) = 0, a(2) = 1, for n &gt; 2, if A079559(n) = 0, a(n) = 2*a(A256992(n)), otherwise a(n) = 1 + 2*a(A256992(n)).
 * @author Gregory Morse
 */
public class A279341 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A279341() {
    super(1, (self, n) -> self.a(self.s(1).intValueExact()).multiply2().add(self.s(0).isOne() ? 1 : 0), "0,1", new A079559(), new A256992());
  }
}
