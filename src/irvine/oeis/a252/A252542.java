package irvine.oeis.a252;

import irvine.oeis.LineSumDiagram;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252542 Number of (n+2)X(n+2) 0..3 arrays with every 3X3 subblock row and diagonal sum equal to 1 3 4 6 or 7 and every 3X3 column and antidiagonal sum not equal to 1 3 4 6 or 7.
 * @author Gregory Morse
 */
public class A252542 extends ArraySelector {

  /** Construct the sequence. */
  public A252542() {
    super(1, new LineSumDiagram(4, 0b11011010, 0b1100100101, 0b11011010, 0b1100100101), 1, n -> new int[] {n, n});
  }
}
