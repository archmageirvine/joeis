package irvine.oeis.a367;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A367915 Sorted positions of first appearances in A367912 (number of multisets that can be obtained by choosing a binary index of each binary index).
 * @author Gregory Morse
 */
public class A367915 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A367915() {
    super(1, 1, new A367912().skip(), new HashSet<Z>()::add);
  }
}
