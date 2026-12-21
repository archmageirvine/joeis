package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A096458 If n is prime, the next prime after the next prime after n. otherwise n.
 * @author Gregory Morse
 */
public class A096458 extends LambdaSequence {

  /** Construct the sequence. */
  public A096458() {
    super(1, n ->
      Z.valueOf(n).abs().isProbablePrime() ? Functions.NEXT_PRIME.z(Functions.NEXT_PRIME.z(Z.valueOf(n))) : Z.valueOf(n));
  }
}
