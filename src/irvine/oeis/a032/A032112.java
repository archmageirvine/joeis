package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.a006.A006155;
import irvine.oeis.gf.EgfSequence;

/**
 * A032112 "BIJ" (reversible, indistinct, labeled) transform of 2,1,1,1...
 * @author Sean A. Irvine
 */
public class A032112 extends EgfSequence {

  /** Construct the sequence. */
  public A032112() {
    super(1, new A006155().s());
  }

  @Override
  public Z a(final long n) {
    return super.a(n).add(2).divide2();
  }
}
