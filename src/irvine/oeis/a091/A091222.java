package irvine.oeis.a091;

import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A091222 Number of irreducible polynomials dividing n-th GF(2)[X]-polynomial, counted with multiplicity.
 * @author Gregory Morse
 */
public class A091222 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A091222() {
    super(1, new A000027(), BinaryPolynomialTransforms::multiplicity);
  }
}
