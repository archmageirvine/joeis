package irvine.oeis.a376;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a246.A246655;

/**
 * A376340 Sorted positions of first appearances in A057820, the sequence of first differences of prime-powers.
 * @author Gregory Morse
 */
public class A376340 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376340() {
    super(1, 1, new DifferenceSequence(1, new A246655()), new HashSet<Z>()::add);
  }
}
