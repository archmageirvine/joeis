package irvine.oeis.a285;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A285172 Column 9 of A285165.
 * @author Gregory Morse
 */
public class A285172 extends TriangleSelector {

  /** Construct the sequence. */
  public A285172() {
    super(10, new A285165(), 0, 0, n -> new int[] {n - 3, 7}, true);
  }
}
