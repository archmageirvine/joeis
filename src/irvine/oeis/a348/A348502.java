package irvine.oeis.a348;

import irvine.math.PrimorialDerivativeTransforms;
import irvine.math.PrimorialDerivativeTransforms.Operation;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A348502 a(n) = A348498(A276086(n)).
 * @author Gregory Morse
 */
public class A348502 extends LambdaSequence {

  /** Construct the sequence. */
  public A348502() {
    super(0, n -> PrimorialDerivativeTransforms.at(Z.valueOf(n), Operation.DERIVATIVE_CONVOLUTION_GCD));
  }
}
