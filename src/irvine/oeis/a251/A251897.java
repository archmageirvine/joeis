package irvine.oeis.a251;

import irvine.oeis.LineSumDiagram;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251897 Number of (n+2)X(n+2) 0..3 arrays with every 3X3 subblock row and column sum unequal to 4 or 5 and every diagonal and antidiagonal sum equal to 4 or 5.
 * @author Gregory Morse
 */
public class A251897 extends ArraySelector {

  /** Construct the sequence. */
  public A251897() {
    super(1, new LineSumDiagram(4, 0b1111001111, 0b1111001111, 0b110000, 0b110000), 1, n -> new int[] {n, n});
  }
}
