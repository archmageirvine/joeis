package irvine.oeis.a271;

import irvine.math.predicate.SumOfTwoPositiveSquares;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000290;

/**
 * A271536 Integers n such that n^2-1 and n^2 are the sum of two nonzero squares.
 * @author Gregory Morse
 */
public class A271536 extends FilterPositionSequence {

  private static final SumOfTwoPositiveSquares SUM = new SumOfTwoPositiveSquares();

  /** Construct the sequence. */
  public A271536() {
    super(1, 1, new A000290().skip(1), k -> SUM.is(k) && SUM.is(k.subtract(Z.ONE)));
  }
}
