package irvine.oeis.a236;

import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A236380 Difference between value of n, when remultiplied "upward", from GF(2)[X] to N, and when remultiplied "downward", from N to GF(2)[X]: a(n) = A234742(n) - A234741(n).
 * @author Gregory Morse
 */
public class A236380 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A236380() {
    super(0, new A001477(), n -> BinaryPolynomialTransforms.ordinaryProduct(n).subtract(BinaryPolynomialTransforms.carrylessProduct(n)));
  }
}
