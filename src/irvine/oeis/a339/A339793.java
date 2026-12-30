package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A339793 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number not occurring earlier that is a multiple of s(a(n-1)), the sum of the proper divisors of a(n-1).
 * @author Gregory Morse
 */
public class A339793 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A339793() {
    super(2);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    return multiple(Functions.ALIQUOT.z(j));
  }
}
