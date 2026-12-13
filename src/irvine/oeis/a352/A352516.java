package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A352516 Number of excedances (parts above the diagonal) of the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A352516 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A352516() {
    super(0, 0, p -> Z.valueOf(CompositionParts.indexComparisons(p, c -> c > 0)));
  }
}
