package irvine.oeis.a038;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a006.A006964;

/**
 * A038059 Number of rooted trees with 3-colored nodes.
 * @author Sean A. Irvine
 */
public class A038059 extends Sequence1 {

  private final A006964 mSource = new A006964();

  @Override
  public Z next() {
    return mSource.next().multiply(3);
  }
}
