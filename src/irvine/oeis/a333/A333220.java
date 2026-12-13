package irvine.oeis.a333;

import irvine.oeis.CompositionParts;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A333220 The number k such that the k-th composition in standard order consists of the prime indices of n in weakly increasing order.
 * @author Gregory Morse
 */
public class A333220 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A333220() {
    super(new A000027(), n -> CompositionParts.rank(CompositionParts.primeIndices(n)));
  }
}
