package irvine.oeis.a120;

import irvine.oeis.a105.A105272;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A120363 Row 5 of array in A105272.
 * @author Gregory Morse
 */
public class A120363 extends TriangleSelector {

  /** Construct the sequence. */
  public A120363() {
    super(5, new A105272(), 1, n -> new int[] {n, 5});
  }
}
