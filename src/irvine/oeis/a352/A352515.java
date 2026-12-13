package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A352515 Number of weak nonexcedances (parts on or below the diagonal) of the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A352515 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A352515() {
    super(0, 0, p -> Z.valueOf(CompositionParts.indexComparisons(p, c -> c <= 0)));
  }
}
