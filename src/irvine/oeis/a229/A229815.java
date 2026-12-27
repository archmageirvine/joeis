package irvine.oeis.a229;

import irvine.math.predicate.SumOfTwoPositiveSquares;
import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003325;

/**
 * A229815 Numbers that are simultaneously the sum of two positive squares and the sum of two positive cubes.
 * @author Gregory Morse
 */
public class A229815 extends FilterSequence {

  /** Construct the sequence. */
  public A229815() {
    super(1, new A003325(), new SumOfTwoPositiveSquares()::is);
  }
}
