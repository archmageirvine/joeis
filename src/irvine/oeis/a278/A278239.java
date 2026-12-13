package irvine.oeis.a278;

import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.a277.A277699;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A278239 a(n) = A278233(A277699(n)).
 * @author Gregory Morse
 */
public class A278239 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A278239() {
    super(1, new A277699(), BinaryPolynomialTransforms::signature);
  }
}
