package irvine.oeis.a305;

import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A305420 Smallest k &gt; n whose binary expansion encodes an irreducible (0,1)-polynomial over GF(2)[X].
 * @author Gregory Morse
 */
public class A305420 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A305420() {
    super(1, new A000027(), n -> BinaryPolynomialTransforms.nextIrreducible(n.add(1)));
  }
}
