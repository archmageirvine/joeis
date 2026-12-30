package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a005.A005044;

/**
 * A337087 Number of integer-sided triangles with perimeter n where the harmonic mean of the side lengths is not an integer.
 * @author Gregory Morse
 */
public class A337087 extends Sequence1 {

  private final Sequence mTotal = new A005044().skip();
  private final Sequence mIntegral = new A337086();

  @Override
  public Z next() {
    return mTotal.next().subtract(mIntegral.next());
  }
}
