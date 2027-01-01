package irvine.oeis.a367;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A367911 Sorted positions of first appearances in A367905.
 * @author Gregory Morse
 */
public class A367911 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A367911() {
    super(1, 1, new A367905().skip(), new HashSet<Z>()::add);
  }
}
