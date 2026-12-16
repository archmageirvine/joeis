package irvine.oeis.a324;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a061.A061168;

/**
 * A324074 Total number of distorted ancestor-successor pairs in all defective (binary) heaps on n elements.
 * @author Gregory Morse
 */
public class A324074 extends Sequence0 {

  private final A061168 mPairs = new A061168();
  private int mN = -1;

  @Override
  public Z next() {
    return ++mN == 0 ? Z.ZERO : Functions.FACTORIAL.z(mN).multiply(mPairs.next()).divide2();
  }
}
