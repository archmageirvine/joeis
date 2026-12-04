package irvine.oeis.a236;

import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A236851 Remultiply n first "upward", from GF(2)[X] to N, and then remultiply that result back "downward", from N to GF(2)[X]: a(n) = A234741(A234742(n)).
 * to GF(2)[X]: a(n) = A234741(A234742(n)).
 * @author Gregory Morse
 */
public class A236851 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A236851() {
    super(0, new A001477(),
      n -> BinaryPolynomialTransforms.carrylessProduct(BinaryPolynomialTransforms.ordinaryProduct(n)));
  }
}
