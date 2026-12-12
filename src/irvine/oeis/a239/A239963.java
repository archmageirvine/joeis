package irvine.oeis.a239;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.group.PrimeRootConditions.Form;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A239963 Number of triangular numbers below prime(n) which are also primitive roots modulo prime(n).
 * @author Gregory Morse
 */
public class A239963 extends LambdaSequence {

  /** Construct the sequence. */
  public A239963() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).form(Form.TRIANGULAR, false)));
  }
}
