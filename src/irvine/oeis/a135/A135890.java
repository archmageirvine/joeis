package irvine.oeis.a135;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A135890 Column 1 of triangle A135888, which equals the matrix cube of triangle A135880; also equals column 1 of triangle A135895.
 * @author Gregory Morse
 */
public class A135890 extends TriangleSelector {

  /** Construct the sequence. */
  public A135890() {
    super(0, new A135888(), 0, 0, n -> new int[] {n + 1, 1}, true);
  }
}
