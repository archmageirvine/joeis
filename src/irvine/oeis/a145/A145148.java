package irvine.oeis.a145;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A145148 6th column of A145142.
 * @author Gregory Morse
 */
public class A145148 extends AbstractSequence {

  /** Construct the sequence. */
  public A145148() {
    super(7);
  }

  private int mN = 5;
  private final BinomialPolynomialRows mRows = new BinomialPolynomialRows();

  @Override
  public Z next() {
    return mRows.scaledCoefficient(++mN, 6);
  }
}
