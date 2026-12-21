package irvine.oeis.a316;

import irvine.math.z.Z;

/**
 * A316849 The table in A316841 with columns concatenated to form a single number.
 * @author Gregory Morse
 */
public class A316849 extends A316841 {

  @Override
  public Z next() {
    advance();
    return new Z(String.valueOf(mI) + mJ + mK);
  }
}
