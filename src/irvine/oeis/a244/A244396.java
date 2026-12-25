package irvine.oeis.a244;

import irvine.oeis.triangle.FareyRowStatistics;

/**
 * A244396 a(n) = Sum_{k=1, n} phi(k)*index(k, n), with phi(k) the Euler totient A000010(k) and index(k,n) the position of 1/k in the n-th row of the Farey sequence of order k, A049805(n,k).
 * @author Gregory Morse
 */
public class A244396 extends FareyRowStatistics {
  /** Construct the sequence. */
  public A244396() {
    super(2);
  }
}
