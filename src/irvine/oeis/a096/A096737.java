package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A096737 a(1) = 2; for n&gt;1: a(n) = integer part of y-value when x=0 in (y-tau(n))/(x-1)=(1-tau(n))/(n-1), tau=A000005.
 * @author Gregory Morse
 */
public class A096737 extends LambdaSequence {

  /** Construct the sequence. */
  public A096737() {
    super(1, n -> n == 1 ? Z.TWO : Functions.SIGMA0.z(n).add(Functions.SIGMA0.l(n) == n ? 1 : 0));
  }
}
