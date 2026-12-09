package irvine.oeis.a172;

import irvine.oeis.PartialProductSequence;
import irvine.oeis.a052.A052918;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.ProductRatioTriangle;

/**
 * A172342 Triangle t(n,k) read by rows: fibonomial ratios c(n)/(c(k)*c(n-k)) where c are partial products of a generalized Fibonacci sequence with multiplier m=5.
 * generalized Fibonacci sequence with multiplier m=5.
 * @author Gregory Morse
 */
public class A172342 extends ProductRatioTriangle {

  /** Construct the sequence. */
  public A172342() {
    super(MemorySequence.cache(0, new PartialProductSequence(new A052918()), 1));
  }
}
