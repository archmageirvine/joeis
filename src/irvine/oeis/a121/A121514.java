package irvine.oeis.a121;

import irvine.oeis.a105.A105272;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A121514 Row 7 of array in A105272.
 * @author Gregory Morse
 */
public class A121514 extends TriangleSelector {

  /** Construct the sequence. */
  public A121514() {
    super(7, new A105272(), 1, n -> new int[] {n, 7});
  }
}
