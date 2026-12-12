package irvine.oeis.a358;

import irvine.oeis.CompositionParts;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A358171
 * @author Gregory Morse
 */
public class A358171 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A358171() {
    super(new A000027(), n -> CompositionParts.rank(CompositionParts.increasedDifferences(CompositionParts.primeIndices(n))));
  }
}
