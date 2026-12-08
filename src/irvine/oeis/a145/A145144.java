package irvine.oeis.a145;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A145144 2nd column of A145142.
 * @author Gregory Morse
 */
public class A145144 extends AbstractSequence {

  /** Construct the sequence. */
  public A145144() {
    super(3);
  }

  private int mN = 1;
  private final BinomialPolynomialRows mRows = new BinomialPolynomialRows();

  @Override
  public Z next() {
    return mRows.scaledCoefficient(++mN, 2);
  }
}
