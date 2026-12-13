package irvine.oeis.a334;

import irvine.oeis.CompositionParts;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A334033 The a(n)-th composition in standard order (graded reverse-lexicographic) is the reversed unsorted prime signature of n.
 * @author Gregory Morse
 */
public class A334033 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A334033() {
    super(new A000027(), n -> CompositionParts.rank(CompositionParts.reverse(CompositionParts.primeExponents(n))));
  }
}
