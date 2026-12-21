package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A305422 GF(2)[X] factorization prime shift towards smaller terms.
 * @author Gregory Morse
 */
public class A305422 extends SimpleTransformSequence {

  /**
   * Replace each irreducible factor by its predecessor, mapping x to 1.
   * @param n nonzero binary polynomial
   * @return shifted polynomial
   */
  public static Z down(final Z n) {
    return A305421.shift(n, BinaryPolynomialTransforms::previousIrreducible);
  }

  /** Construct the sequence. */
  public A305422() {
    super(1, new A000027(), A305422::down);
  }
}
