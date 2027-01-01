package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A108514 If n is a power of 2, a(n)=n; otherwise a(n) = (p-1)*n/p where p = smallest odd prime divisor of n.
 * @author Gregory Morse
 */
public class A108514 extends LambdaSequence {

  /** Construct the sequence. */
  public A108514() {
    super(1, n -> {
      final long odd = n >> Long.numberOfTrailingZeros(n);
      return Z.valueOf(odd == 1 ? n : n - n / Functions.LPF.l(odd));
    });
  }
}
