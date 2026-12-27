package irvine.oeis.a230;

import irvine.math.predicate.SumOfTwoSquares;
import irvine.oeis.FilterSequence;
import irvine.oeis.SumOfLikePowersSequence;

/**
 * A230314 Numbers that are simultaneously the sum of two nonnegative squares and the sum of two nonnegative cubes.
 * @author Gregory Morse
 */
public class A230314 extends FilterSequence {

  /** Construct the sequence. */
  public A230314() {
    super(1, new SumOfLikePowersSequence(3, 0, 2, false), new SumOfTwoSquares()::is);
  }
}
