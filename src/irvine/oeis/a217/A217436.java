package irvine.oeis.a217;

import irvine.oeis.a173.A173403;
import irvine.oeis.triangle.BinomialScaledTriangle;

/**
 * A217436 Triangular array read by rows.  T(n,k) is the number of labeled relations on n elements with exactly k vertices of indegree and outdegree = 0.
 * @author Gregory Morse
 */
public class A217436 extends BinomialScaledTriangle {

  /** Construct the sequence. */
  public A217436() {
    super(new A173403(), false);
  }
}
