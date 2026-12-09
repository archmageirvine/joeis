package irvine.oeis.a172;

import irvine.oeis.PartialProductSequence;
import irvine.oeis.a041.A041025;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.ProductRatioTriangle;

/**
 * A172346 Triangle t(n,k) read by rows: fibonomial ratios c(n)/(c(k)*c(n-k)) where c are partial products of a generalized Fibonacci sequence with multiplier m=8.
 * generalized Fibonacci sequence with multiplier m=8.
 * @author Gregory Morse
 */
public class A172346 extends ProductRatioTriangle {

  /** Construct the sequence. */
  public A172346() {
    super(MemorySequence.cache(0, new PartialProductSequence(new A041025()), 1));
  }
}
