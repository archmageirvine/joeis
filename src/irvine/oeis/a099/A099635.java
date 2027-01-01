package irvine.oeis.a099;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A099635 a(n) = gcd(sum of all prime factors of n, n).
 * @author Gregory Morse
 */
public class A099635 extends LambdaSequence {

  /** Construct the sequence. */
  public A099635() {
    super(1, n -> Functions.SOPF.z(n).gcd(Z.valueOf(n)));
  }
}
