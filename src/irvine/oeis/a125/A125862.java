package irvine.oeis.a125;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A125862 Column 2 of table A125860; also equals row sums of matrix power A097712^2.
 * @author Gregory Morse
 */
public class A125862 extends TriangleSelector {

  /** Construct the sequence. */
  public A125862() {
    super(0, new A125860(), 0, n -> new int[] {n + 2, 2});
  }
}
