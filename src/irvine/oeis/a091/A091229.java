package irvine.oeis.a091;

import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A091229 Smallest k such that n+k is irreducible when interpreted as GF(2)[X]-polynomial.
 * @author Gregory Morse
 */
public class A091229 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A091229() {
    super(0, new A001477(), n -> BinaryPolynomialTransforms.nextIrreducible(n).subtract(n));
  }
}
