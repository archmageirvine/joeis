package irvine.oeis.a349;

import irvine.oeis.a000.A000169;
import irvine.oeis.triangle.LabeledComponentTriangle;

/**
 * A349950 Triangular array read by rows: T(n,k) is the number of partial functions on [n] with exactly k connected components, n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A349950 extends LabeledComponentTriangle {

  /** Construct the sequence. */
  public A349950() {
    super(0, 1, connected(new A000169()));
  }
}
