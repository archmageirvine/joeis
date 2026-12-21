package irvine.oeis.a316;

import irvine.math.z.Z;

/**
 * A316850 The table in A316842 with columns concatenated to form a single number.
 * @author Gregory Morse
 */
public class A316850 extends A316842 {

  @Override
  public Z next() {
    advance();
    return new Z(String.valueOf(mI) + mJ + mK);
  }
}
