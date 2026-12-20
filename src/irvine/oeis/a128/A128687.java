package irvine.oeis.a128;

import irvine.math.z.Z;
import irvine.oeis.a052.A052349;

/**
 * A128687 Smallest odd nonprime such that every subset of a(1), ..., a(n) adds to a nonprime.
 * @author Sean A. Irvine
 */
public class A128687 extends A052349 {

  @Override
  protected Z successor(final Z n) {
    return n.add(2);
  }
}
