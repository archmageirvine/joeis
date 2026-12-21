package irvine.oeis.a193;

import irvine.oeis.a130.A130296;
import irvine.oeis.triangle.AugmentedTriangle;

/**
 * A193094 Augmentation of the triangular array P=A130296 whose n-th row is (n+1,1,1,1,1...,1) for 0&lt;=k&lt;=n.  See Comments.
 * @author Gregory Morse
 */
public class A193094 extends AugmentedTriangle {

  /** Construct the sequence. */
  public A193094() {
    super(0, new A130296());
  }
}
