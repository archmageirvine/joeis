package irvine.oeis.a129;

import irvine.oeis.a092.A092143;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.ProductRatioTriangle;

/**
 * A129439 An analog of Pascal's triangle: T(n,k) = A092143(n)/(A092143(n-k)*A092143(k)), 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A129439 extends ProductRatioTriangle {

  /** Construct the sequence. */
  public A129439() {
    super(MemorySequence.cachedSequence(new A092143().prepend(1)));
  }
}
