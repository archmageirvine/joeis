package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A354960 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number not occurring earlier that is a multiple of the number of proper divisors of a(n-1).
 * @author Gregory Morse
 */
public class A354960 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A354960() {
    super(2);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    return multiple(Functions.TAU.z(j).subtract(1));
  }
}
