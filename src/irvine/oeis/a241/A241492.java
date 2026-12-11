package irvine.oeis.a241;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.group.PrimeRootConditions.Form;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A241492 a(n) = |{0 &lt; g &lt; prime(n): g is a primitive root modulo prime(n) and g is a product of two consecutive integers}|.
 * @author Gregory Morse
 */
public class A241492 extends LambdaSequence {

  /** Construct the sequence. */
  public A241492() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).form(Form.CONSECUTIVE_PRODUCT, false)));
  }
}
