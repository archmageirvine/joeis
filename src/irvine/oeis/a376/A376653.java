package irvine.oeis.a376;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a057.A057820;

/**
 * A376653 Sorted positions of first appearances in the second differences of consecutive prime-powers inclusive (A000961).
 * @author Gregory Morse
 */
public class A376653 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376653() {
    super(1, 1, new DifferenceSequence(1, new A057820()), new HashSet<Z>()::add);
  }
}
