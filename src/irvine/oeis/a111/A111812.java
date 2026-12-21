package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a098.A098539;

/**
 * A111812 Column 3 of triangle A098539, which shifts columns left and up under matrix square.
 * @author Gregory Morse
 */
public class A111812 extends Sequence0 {

  private final A098539 mTriangle = new A098539();
  private int mN = 3;

  @Override
  public Z next() {
    return mTriangle.get(mN++, 3);
  }
}
