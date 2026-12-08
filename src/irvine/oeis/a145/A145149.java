package irvine.oeis.a145;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A145149 7th column of A145142.
 * @author Gregory Morse
 */
public class A145149 extends AbstractSequence {

  /** Construct the sequence. */
  public A145149() {
    super(8);
  }

  private int mN = 6;
  private final BinomialPolynomialRows mRows = new BinomialPolynomialRows();

  @Override
  public Z next() {
    return mRows.scaledCoefficient(++mN, 7);
  }
}
