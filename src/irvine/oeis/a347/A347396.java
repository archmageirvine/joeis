package irvine.oeis.a347;

import irvine.math.PrimorialDerivativeTransforms;
import irvine.math.PrimorialDerivativeTransforms.Operation;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A347396 a(n) = A347395(A276086(n)), where A347395 is Dirichlet convolution of Liouville's lambda with A342001.
 * @author Gregory Morse
 */
public class A347396 extends LambdaSequence {

  /** Construct the sequence. */
  public A347396() {
    super(0, n -> PrimorialDerivativeTransforms.at(Z.valueOf(n), Operation.LIOUVILLE_CONVOLUTION));
  }
}
