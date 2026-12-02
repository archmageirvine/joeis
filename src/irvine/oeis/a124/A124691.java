package irvine.oeis.a124;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A124691 a(n) = lcm(prime(n)+1, prime(n+1)+1) / 2.
 * @author Gregory Morse
 */
public class A124691 extends LambdaSequence {

  /** Construct the sequence. */
  public A124691() {
    super(1, n -> Functions.PRIME.z((long) n).add(1).lcm(Functions.PRIME.z((long) n + 1L).add(1)).divide(2));
  }
}
