package irvine.oeis.a381;

import irvine.math.function.Functions;
import irvine.oeis.a110.A110173;

/**
 * A381747 a(n) is the number of solutions to tau(x) + tau(n-x) = tau(n) where 1 &lt;= x &lt;= floor(n/2).
 * @author Gregory Morse
 */
public class A381747 extends A110173 {

  /** Construct the sequence. */
  public A381747() {
    super(Functions.SIGMA0, false, false);
  }
}
