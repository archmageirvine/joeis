package irvine.oeis.a285;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A285169 Column 6 of A285165.
 * @author Gregory Morse
 */
public class A285169 extends TriangleSelector {

  /** Construct the sequence. */
  public A285169() {
    super(7, new A285165(), 0, 0, n -> new int[] {n - 3, 4}, true);
  }
}
