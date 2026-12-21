package irvine.oeis.a129;

import irvine.oeis.a092.A092287;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.ProductRatioTriangle;

/**
 * A129453 An analog of Pascal's triangle based on A092287. T(n,k) = A092287(n)/(A092287(n-k)*A092287(k)), 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A129453 extends ProductRatioTriangle {

  /** Construct the sequence. */
  public A129453() {
    super(MemorySequence.cachedSequence(new A092287()));
  }
}
