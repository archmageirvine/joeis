package irvine.oeis.a285;

import irvine.oeis.a092.A092918;
import irvine.oeis.triangle.LabeledComponentTriangle;

/**
 * A285616 Triangle read by rows: T(n,k) is the number of hypergraphs on n labeled vertices with exactly k connected components, n&gt;=1, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A285616 extends LabeledComponentTriangle {

  /** Construct the sequence. */
  public A285616() {
    super(1, 1, new A092918());
  }
}
