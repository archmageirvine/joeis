package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A359043
 * @author Gregory Morse
 */
public class A359043 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A359043() {
    super(0, 0, p -> Z.valueOf(CompositionParts.sumPrefixes(p, true)));
  }
}
