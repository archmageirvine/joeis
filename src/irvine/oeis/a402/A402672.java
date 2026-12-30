package irvine.oeis.a402;

import irvine.factor.util.PowerfulNumberUtils;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001597;

/**
 * A402672 Perfect powers of the form m^k, where m is an exponentially odd number and k &gt;= 2.
 * @author Gregory Morse
 */
public class A402672 extends FilterSequence {

  // Reduce to the unique base which is not itself a perfect power.
  static Z base(final Z n) {
    Z b = n;
    Z root;
    while ((root = b.isPower()) != null) {
      b = root;
    }
    return b;
  }

  /** Construct the sequence. */
  public A402672() {
    super(1, new A001597(), k -> PowerfulNumberUtils.allExponents(base(k), e -> (e & 1) != 0));
  }
}
