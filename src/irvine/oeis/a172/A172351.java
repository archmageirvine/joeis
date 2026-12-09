package irvine.oeis.a172;

import irvine.oeis.PartialProductSequence;
import irvine.oeis.a015.A015441;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.ProductRatioTriangle;

/**
 * A172351 Triangle t(n,k) read by rows: fibonomial ratios c(n)/(c(k)*c(n-k)) where c are partial products of a generalized Fibonacci sequence with multiplier m=6.
 * generalized Fibonacci sequence with multiplier m=6.
 * @author Gregory Morse
 */
public class A172351 extends ProductRatioTriangle {

  /** Construct the sequence. */
  public A172351() {
    super(MemorySequence.cache(0, new PartialProductSequence(new A015441().skip()), 1));
  }
}
