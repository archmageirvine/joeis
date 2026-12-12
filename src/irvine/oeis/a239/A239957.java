package irvine.oeis.a239;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.group.PrimeRootConditions.Form;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A239957 a(n) = |{0 &lt; g &lt; prime(n): g is a primitive root modulo prime(n) of the form k^2 + 1}|.
 * @author Gregory Morse
 */
public class A239957 extends LambdaSequence {

  /** Construct the sequence. */
  public A239957() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).form(Form.SQUARE_PLUS_ONE, false)));
  }
}
