package irvine.oeis.a252;

import irvine.oeis.LineSumDiagram;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252326 Number of (n+2)X(n+2) 0..3 arrays with every 3X3 subblock row and column sum equal to 0 3 5 6 or 8 and every 3X3 diagonal and antidiagonal sum not equal to 0 3 5 6 or 8.
 * @author Gregory Morse
 */
public class A252326 extends ArraySelector {

  /** Construct the sequence. */
  public A252326() {
    super(1, new LineSumDiagram(4, 0b101101001, 0b101101001, 0b1010010110, 0b1010010110), 1, n -> new int[] {n, n});
  }
}
