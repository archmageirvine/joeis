package irvine.oeis.a120;

import irvine.oeis.a105.A105272;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A120280 Row 4 of array in A105272.
 * @author Gregory Morse
 */
public class A120280 extends TriangleSelector {

  /** Construct the sequence. */
  public A120280() {
    super(4, new A105272(), 1, n -> new int[] {n, 4});
  }
}
