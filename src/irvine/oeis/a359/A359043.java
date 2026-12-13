package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A359043 Sum of adjusted partial sums of the n-th composition in standard order (A066099). Row sums of A242628.
 * @author Gregory Morse
 */
public class A359043 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A359043() {
    super(0, 0, p -> Z.valueOf(CompositionParts.sumPrefixes(p, true)));
  }
}
