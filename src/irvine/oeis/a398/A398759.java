package irvine.oeis.a398;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialKernelSequence;

/**
 * A398759 a(0) = 1; a(n) = Sum_{k=1..n} binomial(2*n-2,k) * a(n-k).
 * @author Gregory Morse
 */
public class A398759 extends BinomialKernelSequence {

  /** Construct the sequence. */
  public A398759() {
    super((n, k) -> 2 * n - 2, (n, k) -> k, (n, k) -> Z.ONE);
  }
}
