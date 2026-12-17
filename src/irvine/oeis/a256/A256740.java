package irvine.oeis.a256;

import irvine.oeis.LineSumDiagram;
import irvine.oeis.triangle.ArraySelector;

/**
 * A256740 Number of (n+2)X(n+2) 0..1 arrays with no 3x3 subblock diagonal sum 3 and no antidiagonal sum 3 and no row sum 0 and no column sum 0.
 * @author Gregory Morse
 */
public class A256740 extends ArraySelector {

  /** Construct the sequence. */
  public A256740() {
    super(1, new LineSumDiagram(2, 0b1110, 0b1110, 0b111, 0b111), 1, n -> new int[] {n, n});
  }
}
