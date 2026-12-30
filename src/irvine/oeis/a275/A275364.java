package irvine.oeis.a275;

import irvine.oeis.a001.A001187;
import irvine.oeis.triangle.ComponentSizeTriangle;

/**
 * A275364 Triangular array read by rows: T(n,k) is the number of simple labeled graphs on n nodes whose maximal connected component has at most k nodes, n&gt;=1, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A275364 extends ComponentSizeTriangle {

  /** Construct the sequence. */
  public A275364() {
    super(new A001187()::a, true);
  }
}
