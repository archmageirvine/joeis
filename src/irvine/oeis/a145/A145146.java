package irvine.oeis.a145;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A145146 4th column of A145142.
 * @author Gregory Morse
 */
public class A145146 extends AbstractSequence {

  /** Construct the sequence. */
  public A145146() {
    super(5);
  }

  private int mN = 3;
  private final BinomialPolynomialRows mRows = new BinomialPolynomialRows();

  @Override
  public Z next() {
    return mRows.scaledCoefficient(++mN, 4);
  }
}
