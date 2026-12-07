package irvine.oeis.a234;

import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A234742 Product of the binary encodings of the irreducible factors (with multiplicity) of the polynomial over GF(2) whose encoding is n.
 * GF(2) whose encoding is n.
 * @author Gregory Morse
 */
public class A234742 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A234742() {
    super(0, new A001477(), BinaryPolynomialTransforms::ordinaryProduct);
  }
}
