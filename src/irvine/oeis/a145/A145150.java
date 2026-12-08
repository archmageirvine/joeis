package irvine.oeis.a145;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A145150 8th column of A145142.
 * @author Gregory Morse
 */
public class A145150 extends AbstractSequence {

  /** Construct the sequence. */
  public A145150() {
    super(9);
  }

  private int mN = 7;
  private final BinomialPolynomialRows mRows = new BinomialPolynomialRows();

  @Override
  public Z next() {
    return mRows.scaledCoefficient(++mN, 8);
  }
}
