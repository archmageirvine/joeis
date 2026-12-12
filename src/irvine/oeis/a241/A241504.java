package irvine.oeis.a241;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.group.PrimeRootConditions.Form;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A241504 a(n) = |{0 &lt; g &lt; prime(n): g is not only a primitive root modulo prime(n) but also a partition number given by A000041}|.
 * @author Gregory Morse
 */
public class A241504 extends LambdaSequence {

  /** Construct the sequence. */
  public A241504() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).form(Form.PARTITION, false)));
  }
}
