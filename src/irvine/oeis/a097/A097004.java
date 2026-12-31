package irvine.oeis.a097;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a096.A096859;

/**
 * A097004 Function A062402(x)=phi(sigma(x)) is iterated. Starting with 2^n, the n-th power of 2, a(n) is the count of distinct terms arising in trajectory; a(n)=t(n)+c(n)=t+c, where t is the number of transient terms, c is the number of recurrent terms [in the terminal cycle].
 * @author Gregory Morse
 */
public class A097004 extends A096859 {

  /** Construct the sequence. */
  public A097004() {
    super(true);
  }

  @Override
  protected Z step(final Z x) {
    return Functions.SIGMA1.z(Functions.PHI.z(x));
  }
}
