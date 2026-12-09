package irvine.oeis.a172;

import irvine.oeis.PartialProductSequence;
import irvine.oeis.a054.A054413;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.ProductRatioTriangle;

/**
 * A172345 Triangle t(n,k) read by rows: fibonomial ratios c(n)/(c(k)*c(n-k)) where c are partial products of a generalized Fibonacci sequence with multiplier m=7.
 * generalized Fibonacci sequence with multiplier m=7.
 * @author Gregory Morse
 */
public class A172345 extends ProductRatioTriangle {

  /** Construct the sequence. */
  public A172345() {
    super(MemorySequence.cache(0, new PartialProductSequence(new A054413()), 1));
  }
}
