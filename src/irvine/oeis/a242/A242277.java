package irvine.oeis.a242;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.group.PrimeRootConditions.Form;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A242277 Least positive primitive root g &lt; prime(n) mod prime(n) such that g is the sum of the first k primes for some k &gt; 0, or 0 if such a number g does not exist.
 * @author Gregory Morse
 */
public class A242277 extends LambdaSequence {

  /** Construct the sequence. */
  public A242277() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).form(Form.PRIME_PREFIX, true)));
  }
}
