package irvine.oeis.a145;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A145151 9th column of A145142.
 * @author Gregory Morse
 */
public class A145151 extends AbstractSequence {

  /** Construct the sequence. */
  public A145151() {
    super(10);
  }

  private int mN = 8;
  private final BinomialPolynomialRows mRows = new BinomialPolynomialRows();

  @Override
  public Z next() {
    return mRows.scaledCoefficient(++mN, 9);
  }
}
