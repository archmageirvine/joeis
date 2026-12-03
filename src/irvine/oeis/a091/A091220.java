package irvine.oeis.a091;

import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A091220 Number of divisors of the n-th GF(2)[X]-polynomial.
 * @author Gregory Morse
 */
public class A091220 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A091220() {
    super(1, new A000027(), BinaryPolynomialTransforms::divisorCount);
  }
}
