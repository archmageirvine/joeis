package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.oeis.transform.SelfEulerSequence;

/**
 * A317652 Number of free pure symmetric multifunctions whose leaves are an integer partition of n.
 * @author Gregory Morse
 */
public class A317652 extends SelfEulerSequence {

  /** Construct the sequence. */
  public A317652() {
    super(0, Z.ONE);
  }

  @Override
  protected Z advance() {
    Z sum = Z.ONE;
    for (int j = 1; j < mN; ++j) {
      sum = sum.add(mAs.get(j).multiply(mBs.get(mN - j)));
    }
    return sum;
  }
}
