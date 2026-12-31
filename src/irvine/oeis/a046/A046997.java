package irvine.oeis.a046;

import irvine.math.z.Z;
import irvine.oeis.a001.A001183;

/**
 * A046997 Number of Baxter permutations: A001183/2.
 * @author Gregory Morse
 */
public class A046997 extends A001183 {

  @Override
  public Z next() {
    return super.next().divide2();
  }
}
