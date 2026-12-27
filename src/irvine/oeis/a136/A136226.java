package irvine.oeis.a136;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A136226 Column 0 of P^2 where triangle P = A136220; also equals column 1 of square array A136217.
 * @author Gregory Morse
 */
public class A136226 extends TriangleSelector {

  /** Construct the sequence. */
  public A136226() {
    super(new A136225(), 0, n -> new int[] {n, 0});
  }
}
