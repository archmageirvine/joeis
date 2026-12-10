package irvine.oeis.a402;

import irvine.math.api.Matrix;
import irvine.math.group.IntegersMod;
import irvine.math.group.MatrixRing;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a071.A071904;

/**
 * A402737 Odd composite numbers k such that V_k(1) == 1 (mod k) and V_k(2) == 2 (mod k), where V_n(m) is the Lucas sequence defined by V_0(m) = 2, V_1(m) = m, and V_n(m) = m*V_{n-1}(m) + V_{n-2}(m).
 * @author Sean A. Irvine
 */
public class A402737 extends FilterSequence {

  private static final Matrix<Z> M1 = new DefaultMatrix<>(new Z[][] {{Z.ONE, Z.ONE}, {Z.ONE, Z.ZERO}}, Z.ZERO);
  private static final Matrix<Z> M2 = new DefaultMatrix<>(new Z[][] {{Z.TWO, Z.ONE}, {Z.ONE, Z.ZERO}}, Z.ZERO);

  /** Construct the sequence. */
  public A402737() {
    super(1, new A071904(), kk -> {
      final MatrixRing<Z> ring = new MatrixRing<>(2, new IntegersMod(kk));
      return ring.trace(ring.pow(M1, kk)).isOne() && ring.trace(ring.pow(M2, kk)).equals(Z.TWO);
    });
  }
}
