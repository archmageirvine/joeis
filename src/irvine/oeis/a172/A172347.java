package irvine.oeis.a172;

import irvine.oeis.PartialProductSequence;
import irvine.oeis.a006.A006130;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.ProductRatioTriangle;

/**
 * A172347 Triangle t(n,k) read by rows: fibonomial ratios c(n)/(c(k)*c(n-k)) where c are partial products of a generalized Fibonacci sequence with multiplier m=3.
 * generalized Fibonacci sequence with multiplier m=3.
 * @author Gregory Morse
 */
public class A172347 extends ProductRatioTriangle {

  /** Construct the sequence. */
  public A172347() {
    super(MemorySequence.cache(0, new PartialProductSequence(new A006130()), 1));
  }
}
