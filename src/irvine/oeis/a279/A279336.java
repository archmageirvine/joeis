package irvine.oeis.a279;

import java.util.function.UnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.a003.A003961;
import irvine.oeis.a079.A079559;
import irvine.oeis.a256.A256992;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A279336 Permutation of natural numbers: a(1) = 1; for n &gt; 1, if A079559(n) = 0, a(n) = 2*A234016(n), otherwise a(n) = A003961(a(A213714(n))).
 * @author Gregory Morse
 */
public class A279336 extends MultiTransformSequence {

  protected A279336(final boolean recursive, final UnaryOperator<Z> shift) {
    super(1, (self, n) -> {
      final Z rank = self.s(1);
      if (self.s(0).isZero()) {
        return (recursive ? self.a(rank.intValueExact()) : rank).multiply2();
      }
      return shift.apply(self.a(rank.intValueExact()));
    }, "1", new A079559(), new A256992());
  }

  /** Construct the sequence. */
  public A279336() {
    this(false, new A003961()::a);
  }
}
