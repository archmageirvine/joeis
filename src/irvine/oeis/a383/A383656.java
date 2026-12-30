package irvine.oeis.a383;

import irvine.oeis.a323.A323843;
import irvine.oeis.triangle.LabeledComponentTriangle;

/**
 * A383656 Triangular array read by rows: T(n,k) is the number of n-node Stanley graphs containing exactly k connected components, n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A383656 extends LabeledComponentTriangle {

  /** Construct the sequence. */
  public A383656() {
    super(0, 1, new A323843().skip());
  }
}
