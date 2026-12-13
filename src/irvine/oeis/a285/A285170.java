package irvine.oeis.a285;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A285170 Column 7 of A285165.
 * @author Gregory Morse
 */
public class A285170 extends TriangleSelector {

  /** Construct the sequence. */
  public A285170() {
    super(8, new A285165(), 0, 0, n -> new int[] {n - 3, 5}, true);
  }
}
