package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a050.A050351;

/**
 * A032111 "BIJ" (reversible, indistinct, labeled) transform of 2,2,2,2...
 * @author Sean A. Irvine
 */
public class A032111 extends Sequence1 {

  private final A050351 mSource = new A050351();

  {
    mSource.next();
  }

  @Override
  public Z next() {
    return mSource.next().add(1);
  }
}
