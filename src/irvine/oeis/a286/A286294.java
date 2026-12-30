package irvine.oeis.a286;

import irvine.oeis.a274.A274650;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A286294 Leading column of right triangle in A274650.
 * @author Gregory Morse
 */
public class A286294 extends TriangleSelector {

  /** Construct the sequence. */
  public A286294() {
    super(0, new A274650(), 0, n -> new int[] {n, 0});
  }
}
