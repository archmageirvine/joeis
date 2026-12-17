package irvine.oeis.a038;

import irvine.math.z.Z;
import irvine.oeis.a052.A052757;

/**
 * A038079 Number of rooted identity trees with 3-colored nodes.
 * @author Sean A. Irvine
 */
public class A038079 extends A052757 {

  /** Construct the sequence. */
  public A038079() {
    setOffset(1);
    super.next();
  }

  @Override
  public Z next() {
    return super.next().multiply(3);
  }
}
