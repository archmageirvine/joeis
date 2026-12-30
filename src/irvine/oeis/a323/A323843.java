package irvine.oeis.a323;

import irvine.oeis.PrependSequence;
import irvine.oeis.a135.A135922;
import irvine.oeis.triangle.LabeledComponentTriangle;

/**
 * A323843 Number of n-node connected Stanley graphs.
 * @author Gregory Morse
 */
public class A323843 extends PrependSequence {

  /** Construct the sequence. */
  public A323843() {
    super(0, LabeledComponentTriangle.connected(new A135922()), 0);
  }
}
