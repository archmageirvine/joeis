package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.triangle.AugmentedTriangle;

/**
 * A193631 Augmentation of the triangle given by p(n,k)=(3+(-1)^k)/2 for 0&lt;=k&lt;=n.  See Comments.
 * @author Gregory Morse
 */
public class A193631 extends AugmentedTriangle {

  /** Construct the sequence. */
  public A193631() {
    super(0, (n, k) -> (k & 1) == 0 ? Z.TWO : Z.ONE);
  }
}
