package irvine.oeis.a275;

import irvine.math.z.Z;
import irvine.oeis.a274.A274920;

/**
 * A275606 Spiral constructed on the nodes of the triangular net such that a(n) = signum(A274920(n)).
 * @author Gregory Morse
 */
public class A275606 extends A274920 {

  @Override
  public Z next() {
    return Z.valueOf(super.next().signum());
  }
}
