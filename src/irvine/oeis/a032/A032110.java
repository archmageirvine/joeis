package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A032110 "BIJ" (reversible, indistinct, labeled) transform of 0,1,1,1...
 * @author Sean A. Irvine
 */
public class A032110 extends Sequence1 {

  private final A032032 mSource = new A032032();

  {
    mSource.next();
  }

  @Override
  public Z next() {
    return mSource.next().add(1).divide2();
  }
}
