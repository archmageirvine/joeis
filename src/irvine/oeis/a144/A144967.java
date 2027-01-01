package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A144967 Semiprimes n such that n + 1 is divisible by the sum of decimal digits of n.
 * @author Gregory Morse
 */
public class A144967 extends FilterSequence {

  /** Construct the sequence. */
  public A144967() {
    super(1, new A001358(), n -> n.add(1).mod(Functions.DIGIT_SUM.l(n)) == 0);
  }
}
