package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.BitHeapDefects;
import irvine.oeis.Sequence0;

/**
 * A372643 Number of defective (binary) heaps on n elements from the set {0,1} where exactly one ancestor-successor pair does not have the correct order.
 * @author Gregory Morse
 */
public class A372643 extends Sequence0 {

  private final BitHeapDefects mHeaps = new BitHeapDefects(true, 1);
  private int mN = -1;

  @Override
  public Z next() {
    return mHeaps.row(++mN).coeff(1);
  }
}
