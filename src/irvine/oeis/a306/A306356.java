package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.HeapDefects;

/**
 * A306356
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
