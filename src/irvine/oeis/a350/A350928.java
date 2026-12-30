package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.a095.A095258;

/**
 * A350928 {Partial sums of A095258} + 2.
 * @author Gregory Morse
 */
public class A350928 extends A095258 {

  @Override
  public Z next() {
    super.next();
    return mSum;
  }
}
