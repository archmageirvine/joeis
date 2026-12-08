package irvine.oeis.a385;

import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.ProductRatioTriangle;

/**
 * A385626 Table read by rows: T(n, k) = binomial(n, k) * fibonomial(n, k).
 * @author Gregory Morse
 */
public class A385626 extends ProductRatioTriangle {

  /** Construct the sequence. */
  public A385626() {
    super(MemorySequence.cachedSequence(new A385630()));
  }
}
