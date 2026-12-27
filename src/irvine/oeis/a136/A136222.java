package irvine.oeis.a136;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A136222 Column 1 of triangle A136220; also equals column 0 of U^2 = A136233 where U = A136228.
 * @author Gregory Morse
 */
public class A136222 extends TriangleSelector {

  /** Construct the sequence. */
  public A136222() {
    super(new A136220(), 0, n -> new int[] {n + 1, 1});
  }
}
