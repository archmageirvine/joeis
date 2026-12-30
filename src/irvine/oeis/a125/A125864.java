package irvine.oeis.a125;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A125864 Column 4 of table A125860; also equals row sums of matrix power A097712^4.
 * @author Gregory Morse
 */
public class A125864 extends TriangleSelector {

  /** Construct the sequence. */
  public A125864() {
    super(0, new A125860(), 0, n -> new int[] {n + 4, 4});
  }
}
