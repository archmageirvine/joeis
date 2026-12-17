package irvine.oeis.a252;

import irvine.oeis.LineSumDiagram;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252235 Number of (n+2)X(n+2) 0..3 arrays with every 3X3 subblock row and column sum not equal to 1 3 4 6 or 7 and every 3X3 diagonal and antidiagonal sum equal to 1 3 4 6 or 7.
 * @author Gregory Morse
 */
public class A252235 extends ArraySelector {

  /** Construct the sequence. */
  public A252235() {
    super(1, new LineSumDiagram(4, 0b1100100101, 0b1100100101, 0b11011010, 0b11011010), 1, n -> new int[] {n, n});
  }
}
