package irvine.oeis.a125;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A125865 Column 5 of table A125860; also equals row sums of matrix power A097712^5.
 * @author Gregory Morse
 */
public class A125865 extends TriangleSelector {

  /** Construct the sequence. */
  public A125865() {
    super(0, new A125860(), 0, n -> new int[] {n + 5, 5});
  }
}
