package irvine.oeis.a285;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A285166 Column 3 of A285165.
 * @author Gregory Morse
 */
public class A285166 extends TriangleSelector {

  /** Construct the sequence. */
  public A285166() {
    super(4, new A285165(), 0, 0, n -> new int[] {n - 3, 1}, true);
  }
}
