package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A352514 Number of strong nonexcedances (parts below the diagonal) of the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A352514 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A352514() {
    super(0, 0, p -> Z.valueOf(CompositionParts.indexComparisons(p, c -> c < 0)));
  }
}
