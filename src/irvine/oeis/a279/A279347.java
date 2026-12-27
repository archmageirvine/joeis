package irvine.oeis.a279;

import irvine.math.z.Z;
import irvine.oeis.a079.A079559;
import irvine.oeis.a256.A256992;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A279347 Self-inverse permutation of natural numbers: a(1) = 1, a(2) = 2, a(A055938(n)) = A005187(a(n)), a(A005187(n)) = A055938(a(n)).
 * @author Gregory Morse
 */
public class A279347 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A279347() {
    super(1, (self, n) -> {
      final Z k = self.a(self.s(1).intValueExact());
      return self.s(0).isZero() ? k.multiply2().subtract(k.bitCount()) : A279337.missing(k);
    }, "1,2", new A079559(), new A256992());
  }
}
