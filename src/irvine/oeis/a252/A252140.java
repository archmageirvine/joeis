package irvine.oeis.a252;

import irvine.oeis.LineSumDiagram;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252140 Number of (n+2)X(n+2) 0..3 arrays with every 3X3 subblock row and column sum equal to 0 3 5 6 or 7 and every 3X3 diagonal and antidiagonal sum not equal to 0 3 5 6 or 7.
 * @author Gregory Morse
 */
public class A252140 extends ArraySelector {

  /** Construct the sequence. */
  public A252140() {
    super(1, new LineSumDiagram(4, 0b11101001, 0b11101001, 0b1100010110, 0b1100010110), 1, n -> new int[] {n, n});
  }
}
