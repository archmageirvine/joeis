package irvine.oeis.a252;

import irvine.oeis.LineSumDiagram;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252220 Number of (n+2)X(n+2) 0..2 arrays with every 3X3 subblock row and column sum 2 3 or 4 and every diagonal and antidiagonal sum not 2 3 or 4.
 * @author Gregory Morse
 */
public class A252220 extends ArraySelector {

  /** Construct the sequence. */
  public A252220() {
    super(1, new LineSumDiagram(3, 0b11100, 0b11100, 0b1100011, 0b1100011), 1, n -> new int[] {n, n});
  }
}
