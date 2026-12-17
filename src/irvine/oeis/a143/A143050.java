package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.math.zi.Zi;

/**
 * A143050 A nonsense sequence.
 * @author Gregory Morse
 */
public class A143050 extends A143044 {

  @Override
  protected Z component(final Zi z) {
    return z.im();
  }
}
