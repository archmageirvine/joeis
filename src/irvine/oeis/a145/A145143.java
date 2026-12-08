package irvine.oeis.a145;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A145143 1st column of A145142.
 * @author Gregory Morse
 */
public class A145143 extends AbstractSequence {

  /** Construct the sequence. */
  public A145143() {
    super(2);
  }

  private int mN = 0;
  private final BinomialPolynomialRows mRows = new BinomialPolynomialRows();

  @Override
  public Z next() {
    return mRows.scaledCoefficient(++mN, 1);
  }
}
