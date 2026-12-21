package irvine.oeis.a359;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a304.A304818;

/**
 * A359755 Positions of first appearances in the sequence of weighted sums of prime indices (A304818).
 * @author Gregory Morse
 */
public class A359755 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A359755() {
    super(1, 1, new A304818(), new HashSet<Z>()::add);
  }
}
