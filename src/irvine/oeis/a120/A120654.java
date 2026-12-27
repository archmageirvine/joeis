package irvine.oeis.a120;

import irvine.oeis.a105.A105272;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A120654 Row 6 of array in A105272.
 * @author Gregory Morse
 */
public class A120654 extends TriangleSelector {

  /** Construct the sequence. */
  public A120654() {
    super(6, new A105272(), 1, n -> new int[] {n, 6});
  }
}
