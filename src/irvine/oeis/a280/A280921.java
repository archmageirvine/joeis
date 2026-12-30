package irvine.oeis.a280;

import irvine.math.group.MatrixField;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A280921 Degree of SO(n,C), the special orthogonal group, as an algebraic variety.
 * @author Gregory Morse
 */
public class A280921 extends LambdaSequence {

  // Even or odd binomial minors, according to the parity of the dimension.
  static Z minor(final long n) {
    final int size = Math.toIntExact(n / 2);
    final DefaultMatrix<Q> m = new DefaultMatrix<>(size, size, Q.ZERO);
    for (int i = 0; i < size; ++i) {
      final long r = 2L * i + (n & 1);
      for (int j = 0; j < size; ++j) {
        m.set(i, j, new Q(Binomial.binomial(r + 2 * j + (n & 1), r)));
      }
    }
    return new MatrixField<>(size, Rationals.SINGLETON).det(m).toZ();
  }

  /** Construct the sequence. */
  public A280921() {
    super(2, n -> minor(n).shiftLeft(n - 1));
  }
}
