package irvine.oeis.a368;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A368112 Sorted positions of first appearances in A368109 (number of ways to choose a binary index of each binary index).
 * @author Gregory Morse
 */
public class A368112 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A368112() {
    super(1, 1, new A368109().skip(), new HashSet<Z>()::add);
  }
}
