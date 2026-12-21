package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.transform.SelfEulerSequence;

/**
 * A330627 Number of non-isomorphic phylogenetic trees with n nodes.
 * @author Gregory Morse
 */
public class A330627 extends SelfEulerSequence {

  /** Construct the sequence. */
  public A330627() {
    super(1);
  }

  @Override
  protected Z advance() {
    return mN == 1 ? Z.ZERO : mBs.get(mN - 1).subtract(mAs.get(mN - 1)).add(1);
  }
}
