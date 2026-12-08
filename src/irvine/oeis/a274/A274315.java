package irvine.oeis.a274;

import irvine.oeis.a269.A269526;
import irvine.oeis.triangle.ArraySelector;

/**
 * A274315 First row of infinite Sudoku-type array A269526.
 * @author Gregory Morse
 */
public class A274315 extends ArraySelector {

  /** Construct the sequence. */
  public A274315() {
    super(1, new A269526(), 1, n -> new int[] {1, n});
  }
}
