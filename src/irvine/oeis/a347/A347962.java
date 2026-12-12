package irvine.oeis.a347;

import irvine.math.PrimorialDerivativeTransforms;
import irvine.math.PrimorialDerivativeTransforms.Operation;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A347962 a(n) = A347961(A276086(n)), where A347961 is Dirichlet convolution of A342001 with itself.
 * @author Gregory Morse
 */
public class A347962 extends LambdaSequence {

  /** Construct the sequence. */
  public A347962() {
    super(0, n -> PrimorialDerivativeTransforms.at(Z.valueOf(n), Operation.SELF_CONVOLUTION));
  }
}
