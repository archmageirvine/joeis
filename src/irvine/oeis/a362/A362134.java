package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.a360.A360179;

/**
 * A362134 Novel terms in A360179, in order of appearance.
 * @author Gregory Morse
 */
public class A362134 extends A360179 {

  @Override
  public Z next() {
    return Z.valueOf(nextNovel());
  }
}
