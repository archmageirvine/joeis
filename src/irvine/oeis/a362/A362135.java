package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.a360.A360179;

/**
 * A362135 Indices of novel terms in A360179.
 * @author Gregory Morse
 */
public class A362135 extends A360179 {

  @Override
  public Z next() {
    nextNovel();
    return Z.valueOf(position());
  }
}
