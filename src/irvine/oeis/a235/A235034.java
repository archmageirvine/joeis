package irvine.oeis.a235;

import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A235034 Numbers whose prime divisors, when multiplied together without carry-bits (as encodings of polynomials over GF(2), with A048720), produce the original number; numbers for which A234741(n) = n.
 * over GF(2), with A048720), produce the original number; numbers for which A234741(n) = n.
 * @author Gregory Morse
 */
public class A235034 extends FilterSequence {

  /** Construct the sequence. */
  public A235034() {
    super(1, new A001477(), n -> BinaryPolynomialTransforms.carrylessProduct(n).equals(n));
  }
}
