package irvine.oeis.a206;

import irvine.math.api.Matrix;
import irvine.math.group.IntegerField;
import irvine.math.group.MatrixRing;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a184.A184187;

/**
 * A206486 The total walk count in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A206486 extends LambdaSequence {

  /** Construct the sequence. */
  public A206486() {
    super(1, n -> {
      final Matrix<Z> a = A184187.matrix(n, A184187.Type.ADJACENCY);
      final MatrixRing<Z> ring = new MatrixRing<>(a.rows(), IntegerField.SINGLETON);
      Matrix<Z> power = a;
      Z total = Z.ZERO;
      for (int k = 1; k < a.rows(); ++k) {
        if (k > 1) {
          power = ring.multiply(power, a);
        }
        for (int i = 0; i < a.rows(); ++i) {
          for (int j = 0; j < a.rows(); ++j) {
            total = total.add(power.get(i, j));
          }
        }
      }
      return total;
    });
  }
}
