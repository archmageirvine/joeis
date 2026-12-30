package irvine.oeis.a191;

import irvine.oeis.a002.A002416;
import irvine.oeis.triangle.LabeledComponentTriangle;

/**
 * A191249 Triangular array T(n,k) read by rows:  number of labeled relations of the n-set with exactly k connected components.
 * @author Gregory Morse
 */
public class A191249 extends LabeledComponentTriangle {

  /** Construct the sequence. */
  public A191249() {
    super(1, 1, connected(new A002416()));
  }
}
