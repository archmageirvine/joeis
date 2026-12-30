package irvine.oeis.a079;

import irvine.math.z.Z;
import irvine.oeis.a088.A088306;

/**
 * A079331 Values of k at which successive minima of tan(k)/k occur.
 * @author Gregory Morse
 */
public class A079331 extends A088306 {

  @Override
  public Z next() {
    return nextRecord(false);
  }
}
