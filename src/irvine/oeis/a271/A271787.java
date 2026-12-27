package irvine.oeis.a271;

import irvine.math.predicate.SumOfTwoSquares;
import irvine.oeis.FilterSequence;
import irvine.oeis.SumOfLikePowersSequence;

/**
 * A271787 Integers k that are the sum of two nonzero squares while k*(k+1) is not.
 * @author Gregory Morse
 */
public class A271787 extends FilterSequence {

  private static final SumOfTwoSquares SUM = new SumOfTwoSquares();

  /** Construct the sequence. */
  public A271787() {
    // The product of two consecutive positive integers is never a square.
    super(1, new SumOfLikePowersSequence(2, 2, 2, false), k -> !SUM.is(k.multiply(k.add(1))));
  }
}
