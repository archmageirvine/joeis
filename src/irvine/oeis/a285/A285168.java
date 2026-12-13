package irvine.oeis.a285;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A285168 Column 5 of A285165.
 * @author Gregory Morse
 */
public class A285168 extends TriangleSelector {

  /** Construct the sequence. */
  public A285168() {
    super(6, new A285165(), 0, 0, n -> new int[] {n - 3, 3}, true);
  }
}
