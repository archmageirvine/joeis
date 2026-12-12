package irvine.oeis.a347;

import irvine.math.PrimorialDerivativeTransforms;
import irvine.math.PrimorialDerivativeTransforms.Operation;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A347232 a(n) = A346485(A276086(n)), where A346485 is M\u00f6bius transform of A342001.
 * @author Gregory Morse
 */
public class A347232 extends LambdaSequence {

  /** Construct the sequence. */
  public A347232() {
    super(0, n -> PrimorialDerivativeTransforms.at(Z.valueOf(n), Operation.MOBIUS_CONVOLUTION));
  }
}
