package irvine.oeis.a242;

import irvine.oeis.BoundedWindowSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A242141
 * @author Gregory Morse
 */
public class A242141 extends ArraySelector {

  /** Construct the sequence. */
  public A242141() {
    super(1, new BoundedWindowSumArray(6, 3), 1, n -> new int[] {n, 5});
  }
}
