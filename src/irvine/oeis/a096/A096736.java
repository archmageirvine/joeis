package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A096736 a(1) = 2; for n&gt;1: a(n) = integer part of x-value when y=0 in (y-tau(n))/(x-1)=(1-tau(n))/(n-1), tau=A000005.
 * @author Gregory Morse
 */
public class A096736 extends LambdaSequence {

  /** Construct the sequence. */
  public A096736() {
    super(1, n -> {
      final long d = Functions.SIGMA0.l(n);
      return n == 1 ? Z.TWO : Z.valueOf(n + (n - 1) / (d - 1));
    });
  }
}
