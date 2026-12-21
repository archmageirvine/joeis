package irvine.oeis.a359;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a318.A318283;

/**
 * A359754 Positions of first appearances in the sequence of weighted sums of reversed prime indices (A318283).
 * @author Gregory Morse
 */
public class A359754 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A359754() {
    super(1, 1, new A318283(), new HashSet<Z>()::add);
  }
}
