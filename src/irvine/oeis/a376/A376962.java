package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.BinaryHeapLabels;

/**
 * A376962 Number of (binary) heaps of length n whose element set equals {1,2,3}.
 * @author Gregory Morse
 */
public class A376962 extends AbstractSequence {

  private final BinaryHeapLabels mHeaps = new BinaryHeapLabels();
  private int mN = 2;

  /** Construct the sequence. */
  public A376962() {
    super(3);
  }

  @Override
  public Z next() {
    ++mN;
    return mHeaps.onto(mN, 3);
  }
}
