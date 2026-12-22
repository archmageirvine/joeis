package irvine.oeis.a391;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialKernelSequence;

/**
 * A391152 a(0) = 1; a(n) = n * Sum_{k=1..n} binomial(n,k-1) * a(n-k).
 * @author Gregory Morse
 */
public class A391152 extends BinomialKernelSequence {

  /** Construct the sequence. */
  public A391152() {
    super((n, k) -> n, (n, k) -> k - 1, (n, k) -> Z.valueOf(n));
  }
}
