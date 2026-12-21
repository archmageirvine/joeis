package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.oeis.triangle.AugmentedTriangle;

/**
 * A193092 Augmentation of the triangular array P given by p(n,k)=k! for 0&lt;=k&lt;=n.  See Comments.
 * @author Gregory Morse
 */
public class A193092 extends AugmentedTriangle {

  /** Construct the sequence. */
  public A193092() {
    super(0, (n, k) -> Functions.FACTORIAL.z(k));
  }
}
