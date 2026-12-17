package irvine.oeis.a251;

import irvine.oeis.LineSumDiagram;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251868 Number of (n+2)X(n+2) 0..3 arrays with every 3X3 subblock row and column sum not 2 4 5 or 7 and every diagonal and antidiagonal sum 2 4 5 or 7.
 * @author Gregory Morse
 */
public class A251868 extends ArraySelector {

  /** Construct the sequence. */
  public A251868() {
    super(1, new LineSumDiagram(4, 0b1101001011, 0b1101001011, 0b10110100, 0b10110100), 1, n -> new int[] {n, n});
  }
}
