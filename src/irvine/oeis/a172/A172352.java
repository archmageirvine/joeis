package irvine.oeis.a172;

import irvine.oeis.PartialProductSequence;
import irvine.oeis.a015.A015442;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.ProductRatioTriangle;

/**
 * A172352 Triangle t(n,k) read by rows: fibonomial ratios c(n)/(c(k)*c(n-k)) where c are partial products of a generalized Fibonacci sequence with multiplier m=7.
 * generalized Fibonacci sequence with multiplier m=7.
 * @author Gregory Morse
 */
public class A172352 extends ProductRatioTriangle {

  /** Construct the sequence. */
  public A172352() {
    super(MemorySequence.cache(0, new PartialProductSequence(new A015442().skip()), 1));
  }
}
