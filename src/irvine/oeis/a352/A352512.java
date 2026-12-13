package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A352512 Number of fixed points in the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A352512 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A352512() {
    super(0, 0, p -> Z.valueOf(CompositionParts.indexComparisons(p, c -> c == 0)));
  }
}
