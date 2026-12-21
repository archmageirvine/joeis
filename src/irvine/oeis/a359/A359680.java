package irvine.oeis.a359;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A359680 Positions of first appearances in the sequence of zero-based weighted sums of reversed prime indices (A359677).
 * @author Gregory Morse
 */
public class A359680 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A359680() {
    super(1, 1, new A359677(), new HashSet<Z>()::add);
  }
}
