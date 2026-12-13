package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A359042 Sum of partial sums of the n-th composition in standard order (A066099).
 * @author Gregory Morse
 */
public class A359042 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A359042() {
    super(0, 0, p -> Z.valueOf(CompositionParts.sumPrefixes(p, false)));
  }
}
