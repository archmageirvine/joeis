package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.BinaryHeapLabels;

/**
 * A376963 Number of (binary) heaps of length n whose element set equals {1,2,3,4}.
 * @author Gregory Morse
 */
public class A376963 extends AbstractSequence {

  private final BinaryHeapLabels mHeaps = new BinaryHeapLabels();
  private int mN = 3;

  /** Construct the sequence. */
  public A376963() {
    super(4);
  }

  @Override
  public Z next() {
    ++mN;
    return mHeaps.onto(mN, 4);
  }
}
