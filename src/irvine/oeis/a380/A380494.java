package irvine.oeis.a380;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A380494 a(1) = 1. For n &gt; 1 a(n) is the smallest positive integer not yet in the sequence which is divisible by A007953(a(n-1)) + 1.
 * @author Gregory Morse
 */
public class A380494 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A380494() {
    super(1);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    return multiple(Functions.DIGIT_SUM.z(j).add(1));
  }
}
