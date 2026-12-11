package irvine.oeis.a348;

import irvine.math.PrimorialDerivativeTransforms;
import irvine.math.PrimorialDerivativeTransforms.Operation;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A348501 a(n) = A348496(A276086(n)), where A348496(n) = A348495(n) / A003557(n).
 * @author Gregory Morse
 */
public class A348501 extends LambdaSequence {

  /** Construct the sequence. */
  public A348501() {
    super(0, n -> PrimorialDerivativeTransforms.at(Z.valueOf(n), Operation.PILLAI_CONVOLUTION_GCD));
  }
}
