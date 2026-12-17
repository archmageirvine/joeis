package irvine.oeis.a206;

import irvine.math.api.Matrix;
import irvine.math.group.IntegerField;
import irvine.math.group.MatrixRing;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a184.A184187;

/**
 * A206489 The permanent of the distance matrix of the rooted tree having Matula number n.
 * @author Gregory Morse
 */
public class A206489 extends LambdaSequence {

  /** Construct the sequence. */
  public A206489() {
    super(1, n -> {
      final Matrix<Z> m = A184187.matrix(n, A184187.Type.DISTANCE);
      return new MatrixRing<>(m.rows(), IntegerField.SINGLETON).permanent(m);
    });
  }
}
