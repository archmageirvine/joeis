package irvine.oeis.a236;

import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A236852 Remultiply n first "downward", from N to GF(2)[X], and then remultiply that result back "upward", from GF(2)[X] to N: a(n) = A234742(A234741(n)).
 * GF(2)[X] to N: a(n) = A234742(A234741(n)).
 * @author Gregory Morse
 */
public class A236852 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A236852() {
    super(0, new A001477(),
      n -> BinaryPolynomialTransforms.ordinaryProduct(BinaryPolynomialTransforms.carrylessProduct(n)));
  }
}
