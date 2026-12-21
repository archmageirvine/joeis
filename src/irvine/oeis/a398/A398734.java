package irvine.oeis.a398;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialKernelSequence;

/**
 * A398734 a(0) = 1; a(n) = Sum_{k=1..n} binomial(2*n-1,k) * a(n-k).
 * @author Gregory Morse
 */
public class A398734 extends BinomialKernelSequence {

  /** Construct the sequence. */
  public A398734() {
    super((n, k) -> 2 * n - 1, (n, k) -> k, (n, k) -> Z.ONE);
  }
}
