package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.oeis.a116.A116199;

/**
 * A128853 a(n) is the number of positive divisors of n which are coprime to phi(n) = A000010(n).
 * @author Gregory Morse
 */
public class A128853 extends A116199 {

  /** Construct the sequence. */
  public A128853() {
    super(Functions.PHI);
  }
}
