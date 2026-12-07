package irvine.oeis.a274;

import irvine.oeis.a269.A269526;
import irvine.oeis.triangle.ArraySelector;

/**
 * A274791 Fourth row of infinite Sudoku-type array A269526.
 * @author Gregory Morse
 */
public class A274791 extends ArraySelector {

  /** Construct the sequence. */
  public A274791() {
    super(1, new A269526(), 1, n -> new int[] {4, n});
  }
}
