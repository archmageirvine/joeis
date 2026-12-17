package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.base.DivisiblePrefixes;

/**
 * A228007 The largest n-digit number whose first k digits are divisible by k^2 for k = 1..n.
 * @author Georg Fischer
 */
public class A228007 extends DivisiblePrefixes {

  /** Construct the sequence. */
  public A228007() {
    super(k -> Z.valueOf(k * k), Mode.MAX);
  }
}
