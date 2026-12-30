package irvine.oeis.a105;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A105558 Central terms in even-indexed rows of triangle A105556 and thus equals the n-th row sum of the n-th matrix power of the Narayana triangle A001263.
 * @author Gregory Morse
 */
public class A105558 extends TriangleSelector {

  /** Construct the sequence. */
  public A105558() {
    super(0, new A105556(), 0, n -> new int[] {2 * n, n});
  }
}
