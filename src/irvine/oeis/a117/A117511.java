package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A117511 Triangular numbers for which the sum of the digits equals the sum of the digits of the next triangular number.
 * @author Gregory Morse
 */
public class A117511 extends FilterSequence {

  /** Construct the sequence. */
  public A117511() {
    super(1, new A000217(), (k, n) -> Functions.DIGIT_SUM.l(n) == Functions.DIGIT_SUM.l(n.add(k + 1L)));
  }
}
