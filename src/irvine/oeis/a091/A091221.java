package irvine.oeis.a091;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A091221 Number of distinct irreducible polynomials dividing n-th GF(2)[X]-polynomial.
 * @author Gregory Morse
 */
public class A091221 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A091221() {
    super(1, new A000027(), n -> Z.valueOf(BinaryPolynomial.factor(n).size()));
  }
}
