package irvine.oeis.a376;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a053.A053289;

/**
 * A376268 Sorted positions of first appearances in the first differences (A053289) of perfect-powers (A001597).
 * @author Gregory Morse
 */
public class A376268 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376268() {
    super(1, 1, new A053289(), new HashSet<Z>()::add);
  }
}
