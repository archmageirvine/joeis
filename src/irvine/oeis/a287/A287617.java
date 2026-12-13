package irvine.oeis.a287;

import irvine.oeis.a045.A045847;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A287617 Main diagonal of A045847.
 * @author Gregory Morse
 */
public class A287617 extends TriangleSelector {

  /** Construct the sequence. */
  public A287617() {
    super(0, new A045847(), 0, n -> new int[] {2 * n, n});
  }
}
