package irvine.oeis.a377;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A377897 Numbers k such that k + PrimePi(k) is even.
 * @author Gregory Morse
 */
public class A377897 extends FilterSequence {

  /** Construct the sequence. */
  public A377897() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.add(Functions.PRIME_PI.z(n)).isEven());
  }
}
