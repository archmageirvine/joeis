package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A089497 mu(prime(n)+1) - mu(prime(n)-1), where mu is the Moebius function.
 * @author Gregory Morse
 */
public class A089497 extends LambdaSequence {

  /** Construct the sequence. */
  public A089497() {
    super(2, n ->
      Functions.MOBIUS.z(Functions.PRIME.z(n).add(1)).subtract(Functions.MOBIUS.z(Functions.PRIME.z(n)
        .subtract(1))));
  }
}
