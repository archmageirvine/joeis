package irvine.oeis.a125;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A125863 Column 3 of table A125860; also equals row sums of matrix power A097712^3.
 * @author Gregory Morse
 */
public class A125863 extends TriangleSelector {

  /** Construct the sequence. */
  public A125863() {
    super(0, new A125860(), 0, n -> new int[] {n + 3, 3});
  }
}
