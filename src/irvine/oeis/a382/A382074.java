package irvine.oeis.a382;

import irvine.math.function.Functions;
import irvine.oeis.a110.A110173;

/**
 * A382074 a(n) is the number of solutions to phi(x) + phi(n-x) = phi(n) where 1 &lt;= x &lt;= floor(n/2).
 * @author Gregory Morse
 */
public class A382074 extends A110173 {

  /** Construct the sequence. */
  public A382074() {
    super(Functions.PHI, false, false);
  }
}
