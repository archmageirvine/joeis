package irvine.oeis.a278;

import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A278233 Filter-sequence for GF(2)[X]-factorization: sequence that gives the least natural number with the same prime signature that (0, 1)-polynomial encoded in the binary expansion of n has when it is factored over GF(2).
 * prime signature that (0, 1)-polynomial encoded in the binary expansion of n has when it is factored over GF(2).
 * @author Gregory Morse
 */
public class A278233 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A278233() {
    super(1, new A000027(), BinaryPolynomialTransforms::signature);
  }
}
