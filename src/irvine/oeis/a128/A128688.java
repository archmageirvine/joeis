package irvine.oeis.a128;

import irvine.math.z.Z;
import irvine.oeis.a052.A052349;

/**
 * A128688 a(1)=1. For n&gt;1, a(n) is the smallest even number such that every subset of a(1), ..., a(n) adds to a nonprime.
 * @author Sean A. Irvine
 */
public class A128688 extends A052349 {

  @Override
  protected Z successor(final Z n) {
    return n.isOdd() ? n.add(1) : n.add(2);
  }
}
