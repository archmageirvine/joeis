package irvine.oeis.a285;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A285171 Column 8 of A285165.
 * @author Gregory Morse
 */
public class A285171 extends TriangleSelector {

  /** Construct the sequence. */
  public A285171() {
    super(9, new A285165(), 0, 0, n -> new int[] {n - 3, 6}, true);
  }
}
