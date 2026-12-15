package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.BitHeapDefects;
import irvine.oeis.Sequence0;

/**
 * A372628 Number of defective (binary) heaps on n elements from the set {0,1} with exactly one defect.
 * @author Gregory Morse
 */
public class A372628 extends Sequence0 {

  private final BitHeapDefects mHeaps = new BitHeapDefects(false, 1);
  private int mN = -1;

  @Override
  public Z next() {
    return mHeaps.row(++mN).coeff(1);
  }
}
