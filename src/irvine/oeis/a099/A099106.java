package irvine.oeis.a099;

import irvine.math.z.Z;

/**
 * A099106 Values of y associated with A099105.
 * @author Georg Fischer
 */
public class A099106 extends A099105 {

  @Override
  protected Z select(final Z x, final Z y) {
    return y;
  }
}
