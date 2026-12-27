package irvine.oeis.a194;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A194039 Sum of nonprime divisors of n^2 + 1.
 * @author Gregory Morse
 */
public class A194039 extends LambdaSequence {

  /** Construct the sequence. */
  public A194039() {
    super(1, n -> DivisorAggregate.sum(Z.valueOf(n).square().add(Z.ONE), d -> !(d.isProbablePrime()) ? d : Z.ZERO));
  }
}
