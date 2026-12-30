package irvine.oeis.a305;

import irvine.math.z.Z;

/**
 * A305676 a(n) = A305671(A305672(n)).
 * @author Gregory Morse
 */
public class A305676 extends A305672 {

  @Override
  public Z next() {
    super.next();
    return value();
  }
}
