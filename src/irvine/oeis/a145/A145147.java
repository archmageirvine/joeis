package irvine.oeis.a145;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A145147 5th column of A145142.
 * @author Gregory Morse
 */
public class A145147 extends AbstractSequence {

  /** Construct the sequence. */
  public A145147() {
    super(6);
  }

  private int mN = 4;
  private final BinomialPolynomialRows mRows = new BinomialPolynomialRows();

  @Override
  public Z next() {
    return mRows.scaledCoefficient(++mN, 5);
  }
}
