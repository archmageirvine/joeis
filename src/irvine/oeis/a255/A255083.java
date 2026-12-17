package irvine.oeis.a255;

import irvine.oeis.LineSumDiagram;
import irvine.oeis.triangle.ArraySelector;

/**
 * A255083 Number of (n+2)X(n+2) 0..1 arrays with no 3x3 subblock diagonal sum 1 and no antidiagonal sum 2 and no row sum 0 and no column sum 0.
 * @author Gregory Morse
 */
public class A255083 extends ArraySelector {

  /** Construct the sequence. */
  public A255083() {
    super(1, new LineSumDiagram(2, 0b1110, 0b1110, 0b1101, 0b1011), 1, n -> new int[] {n, n});
  }
}
