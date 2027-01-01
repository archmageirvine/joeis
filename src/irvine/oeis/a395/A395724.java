package irvine.oeis.a395;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.BinomialKernelSequence;

/**
 * A395724 a(0) = 1; a(n) = Sum_{k=0..floor((n-1)/2)} (-1)^k * binomial(n,2*k+1)^2 * a(n-2*k-1).
 * @author Gregory Morse
 */
public class A395724 extends BinomialKernelSequence {

  /** Construct the sequence. */
  public A395724() {
    super((n, k) -> n, (n, k) -> k, (n, k) -> (k & 1) == 0 ? Z.ZERO : Functions.BINOMIAL.z(n, k).multiply((k & 2) == 0 ? 1 : -1));
  }
}
