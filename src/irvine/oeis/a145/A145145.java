package irvine.oeis.a145;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A145145 3rd column of A145142.
 * @author Gregory Morse
 */
public class A145145 extends AbstractSequence {

  /** Construct the sequence. */
  public A145145() {
    super(4);
  }

  private int mN = 2;
  private final BinomialPolynomialRows mRows = new BinomialPolynomialRows();

  @Override
  public Z next() {
    return mRows.scaledCoefficient(++mN, 3);
  }
}
