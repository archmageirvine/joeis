package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.oeis.a116.A116199;

/**
 * A128830 a(n) = the number of positive divisors of n which are coprime to d(n), where d(n) = the number of positive divisors of n.
 * @author Gregory Morse
 */
public class A128830 extends A116199 {

  /** Construct the sequence. */
  public A128830() {
    super(Functions.SIGMA0);
  }
}
