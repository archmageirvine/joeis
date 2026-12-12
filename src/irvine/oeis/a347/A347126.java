package irvine.oeis.a347;

import irvine.math.PrimorialDerivativeTransforms;
import irvine.math.PrimorialDerivativeTransforms.Operation;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A347126 a(n) = A347129(A276086(n)).
 * @author Gregory Morse
 */
public class A347126 extends LambdaSequence {

  /** Construct the sequence. */
  public A347126() {
    super(0, n -> PrimorialDerivativeTransforms.at(Z.valueOf(n), Operation.IDENTITY_CONVOLUTION));
  }
}
