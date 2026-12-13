package irvine.oeis.a091;

import irvine.oeis.a060.A060063;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A091742 Second column (m=1) of triangle A060063.
 * @author Gregory Morse
 */
public class A091742 extends TriangleSelector {

  /** Construct the sequence. */
  public A091742() {
    super(1, new A060063(), 0, n -> new int[] {n, 1});
  }
}
