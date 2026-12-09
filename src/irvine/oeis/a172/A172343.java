package irvine.oeis.a172;

import irvine.oeis.PartialProductSequence;
import irvine.oeis.a005.A005668;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.ProductRatioTriangle;

/**
 * A172343 Triangle t(n,k) read by rows: fibonomial ratios c(n)/(c(k)*c(n-k)) where c are partial products of a generalized Fibonacci sequence with multiplier m=6.
 * generalized Fibonacci sequence with multiplier m=6.
 * @author Gregory Morse
 */
public class A172343 extends ProductRatioTriangle {

  /** Construct the sequence. */
  public A172343() {
    super(MemorySequence.cache(0, new PartialProductSequence(new A005668().skip()), 1));
  }
}
