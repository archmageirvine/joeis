package irvine.oeis.a285;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A285167 Column 4 of A285165.
 * @author Gregory Morse
 */
public class A285167 extends TriangleSelector {

  /** Construct the sequence. */
  public A285167() {
    super(5, new A285165(), 0, 0, n -> new int[] {n - 3, 2}, true);
  }
}
