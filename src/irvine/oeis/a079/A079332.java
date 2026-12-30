package irvine.oeis.a079;

import irvine.math.z.Z;
import irvine.oeis.a088.A088306;

/**
 * A079332 Values of n at which successive maxima of tan(n)/n occur.
 * @author Gregory Morse
 */
public class A079332 extends A088306 {

  @Override
  public Z next() {
    return nextRecord(true);
  }
}
