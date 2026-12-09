package irvine.oeis.a172;

import irvine.oeis.PartialProductSequence;
import irvine.oeis.a006.A006190;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.ProductRatioTriangle;

/**
 * A172339 Triangle t(n,k) read by rows: fibonomial ratios c(n)/(c(k)*c(n-k)) where c are partial products of a generalized Fibonacci sequence with multiplier m=3.
 * generalized Fibonacci sequence with multiplier m=3.
 * @author Gregory Morse
 */
public class A172339 extends ProductRatioTriangle {

  /** Construct the sequence. */
  public A172339() {
    super(MemorySequence.cache(0, new PartialProductSequence(new A006190().skip()), 1));
  }
}
