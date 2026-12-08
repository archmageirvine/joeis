package irvine.oeis.a274;

import irvine.oeis.a269.A269526;
import irvine.oeis.triangle.ArraySelector;

/**
 * A274614 Third column of array in A269526.
 * @author Gregory Morse
 */
public class A274614 extends ArraySelector {

  /** Construct the sequence. */
  public A274614() {
    super(1, new A269526(), 1, n -> new int[] {n, 3});
  }
}
