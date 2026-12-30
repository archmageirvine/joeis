package irvine.oeis.a152;

import irvine.oeis.triangle.Inverse;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A152289 Column 0 of matrix inverse of triangle A152285.
 * @author Gregory Morse
 */
public class A152289 extends TriangleSelector {

  /** Construct the sequence. */
  public A152289() {
    super(0, new Inverse(new A152285()), 0, n -> new int[] {n, 0});
  }
}
