package irvine.oeis.a335;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A335285 a(n) is the greatest possible greatest part of any partition of n into prime parts.
 * @author Gregory Morse
 */
public class A335285 extends LambdaSequence {

  /** Construct the sequence. */
  public A335285() {
    super(2, n -> Functions.PREV_PRIME.z(n == 2 || (n & 1) != 0 ? n + 1 : n - 1));
  }
}
