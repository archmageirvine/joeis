package irvine.oeis.a172;

import irvine.oeis.PartialProductSequence;
import irvine.oeis.a006.A006131;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.ProductRatioTriangle;

/**
 * A172349 Triangle t(n,k) read by rows: fibonomial ratios c(n)/(c(k)*c(n-k)) where c are partial products of a generalized Fibonacci sequence with multiplier m=4.
 * generalized Fibonacci sequence with multiplier m=4.
 * @author Gregory Morse
 */
public class A172349 extends ProductRatioTriangle {

  /** Construct the sequence. */
  public A172349() {
    super(MemorySequence.cache(0, new PartialProductSequence(new A006131()), 1));
  }
}
