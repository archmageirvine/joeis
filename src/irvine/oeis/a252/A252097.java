package irvine.oeis.a252;

import irvine.oeis.LineSumDiagram;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252097 Number of (n+2)X(n+2) 0..3 arrays with every 3X3 subblock row and column sum equal to 0 3 4 6 or 7 and every 3X3 diagonal and antidiagonal sum not equal to 0 3 4 6 or 7.
 * @author Gregory Morse
 */
public class A252097 extends ArraySelector {

  /** Construct the sequence. */
  public A252097() {
    super(1, new LineSumDiagram(4, 0b11011001, 0b11011001, 0b1100100110, 0b1100100110), 1, n -> new int[] {n, n});
  }
}
