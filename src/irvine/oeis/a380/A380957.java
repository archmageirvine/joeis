package irvine.oeis.a380;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A380957 Sorted positions of first appearances in A380955 (sum of prime indices minus sum of distinct prime indices).
 * @author Gregory Morse
 */
public class A380957 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A380957() {
    super(1, 1, new A380955(), new HashSet<Z>()::add);
  }
}
