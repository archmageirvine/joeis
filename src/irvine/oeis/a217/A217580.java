package irvine.oeis.a217;

import irvine.oeis.a054.A054545;
import irvine.oeis.triangle.BinomialScaledTriangle;

/**
 * A217580 Triangular array read by rows. T(n,k) is the number of labeled digraphs on n nodes with exactly k isolated nodes. 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A217580 extends BinomialScaledTriangle {

  /** Construct the sequence. */
  public A217580() {
    super(new A054545(), false);
  }
}
