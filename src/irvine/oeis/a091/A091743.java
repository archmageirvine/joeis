package irvine.oeis.a091;

import irvine.oeis.a060.A060063;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A091743 Third column (m=2) of triangle A060063 divided by 9.
 * @author Gregory Morse
 */
public class A091743 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A091743() {
    super(2, new TriangleSelector(2, new A060063(), 0, n -> new int[] {n, 2}), k -> k.divide(9));
  }
}
