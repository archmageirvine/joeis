package irvine.oeis.a357;

import irvine.oeis.CompositionParts;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A357877 The a(n)-th composition in standard order is the sequence of run-sums of the prime indices of n.
 * @author Gregory Morse
 */
public class A357877 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A357877() {
    super(new A000027(), n -> CompositionParts.rank(CompositionParts.runSums(CompositionParts.primeIndices(n))));
  }
}
