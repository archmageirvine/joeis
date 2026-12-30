package irvine.oeis.a344;

import irvine.oeis.a001.A001500;
import irvine.oeis.triangle.LabeledComponentTriangle;

/**
 * A344379 Triangle read by rows: T(n,k) is the number of labeled 3-regular digraphs (multiple arcs and loops allowed) on n nodes with k components.
 * @author Gregory Morse
 */
public class A344379 extends LabeledComponentTriangle {

  /** Construct the sequence. */
  public A344379() {
    super(1, 1, connected(new A001500()));
  }
}
