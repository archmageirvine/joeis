package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.HeapDefects;

/**
 * A306356 Number of defective (binary) heaps on n elements with floor(n/2) defects.
 * @author Gregory Morse
 */
public class A306356 extends HeapDefects {

  private int mN = 0;

  @Override
  public Z next() {
    final Z[] counts = row(mN++);
    return counts[counts.length - 1];
  }
}
