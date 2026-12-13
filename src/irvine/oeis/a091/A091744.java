package irvine.oeis.a091;

import irvine.oeis.a060.A060063;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A091744 Fourth column (m=3) of triangle A060063 divided by 9.
 * @author Gregory Morse
 */
public class A091744 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A091744() {
    super(3, new TriangleSelector(3, new A060063(), 0, n -> new int[] {n, 3}), k -> k.divide(9));
  }
}
