package irvine.oeis.a398;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialKernelSequence;

/**
 * A398732 a(0) = 1; a(n) = Sum_{k=1..n} binomial(n^2,k) * a(n-k).
 * @author Gregory Morse
 */
public class A398732 extends BinomialKernelSequence {

  /** Construct the sequence. */
  public A398732() {
    super((n, k) -> n * n, (n, k) -> k, (n, k) -> Z.ONE);
  }
}
