package irvine.oeis.a348;

import irvine.math.PrimorialDerivativeTransforms;
import irvine.math.PrimorialDerivativeTransforms.Operation;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A348500 a(n) = A348494(A276086(n)).
 * @author Gregory Morse
 */
public class A348500 extends LambdaSequence {

  /** Construct the sequence. */
  public A348500() {
    super(0, n -> PrimorialDerivativeTransforms.at(Z.valueOf(n), Operation.PILLAI_DERIVATIVE_GCD));
  }
}
