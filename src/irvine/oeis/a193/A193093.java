package irvine.oeis.a193;

import irvine.oeis.a094.A094727;
import irvine.oeis.triangle.AugmentedTriangle;

/**
 * A193093 Augmentation of the triangular array P=A094727 given by p(n,k)=n+k+1 for 0&lt;=k&lt;=n.  See Comments.
 * @author Gregory Morse
 */
public class A193093 extends AugmentedTriangle {

  /** Construct the sequence. */
  public A193093() {
    super(0, new A094727());
  }
}
