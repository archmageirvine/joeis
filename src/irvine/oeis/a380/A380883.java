package irvine.oeis.a380;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A380883 a(n) is the smallest multiple of prime(n) which contains every decimal digit of prime(n), including repetitions.
 * @author Gregory Morse
 */
public class A380883 extends LambdaSequence {

  /** Construct the sequence. */
  public A380883() {
    super(1, n -> A380885.leastMultiple(Functions.PRIME.z(n)));
  }
}
