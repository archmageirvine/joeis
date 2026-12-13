package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A334968 Number of possible sums of subsequences (not necessarily contiguous) of the n-th composition in standard order (A066099).
 * @author Gregory Morse
 */
public class A334968 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A334968() {
    super(0, 0, p -> Z.valueOf(CompositionParts.subsetSums(p).bitCount()));
  }
}
