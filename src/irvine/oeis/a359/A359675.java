package irvine.oeis.a359;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A359675 Positions of first appearances in the sequence of zero-based weighted sums of prime indices (A359674).
 * @author Gregory Morse
 */
public class A359675 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A359675() {
    super(1, 1, new A359674(), new HashSet<Z>()::add);
  }
}
