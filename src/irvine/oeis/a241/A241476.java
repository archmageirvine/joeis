package irvine.oeis.a241;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.group.PrimeRootConditions.Form;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A241476 Least positive primitive root g &lt; prime(n) modulo prime(n) with g - 1 a square, or 0 if such a number g does not exist.
 * @author Gregory Morse
 */
public class A241476 extends LambdaSequence {

  /** Construct the sequence. */
  public A241476() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).form(Form.SQUARE_PLUS_ONE, true)));
  }
}
