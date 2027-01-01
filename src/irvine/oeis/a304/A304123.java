package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.a127.A127789;

/**
 * A304123 Denominators of records low values of the ratio n*3^A006667(n)/2^A006666(n).
 * @author Gregory Morse
 */
public class A304123 extends A127789 {

  @Override
  public Z next() {
    super.next();
    return mRecord.den();
  }
}
