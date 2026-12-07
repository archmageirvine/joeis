package irvine.oeis.a305;

import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A305419 Largest k &lt; n whose binary expansion encodes an irreducible (0,1)-polynomial over GF(2)[X], with a(1) = a(2) = 1.
 * = a(2) = 1.
 * @author Gregory Morse
 */
public class A305419 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A305419() {
    super(1, new A000027(), BinaryPolynomialTransforms::previousIrreducible);
  }
}
