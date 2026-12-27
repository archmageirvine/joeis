package irvine.oeis.a324;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A324798 a(n) = floor(sqrt(2)*prime(n)) - prime(n+1).
 * @author Gregory Morse
 */
public class A324798 extends LambdaSequence {

  /** Construct the sequence. */
  public A324798() {
    super(1, n -> Functions.PRIME.z(n).square().multiply2().sqrt().subtract(Functions.PRIME.z(n + 1)));
  }
}
