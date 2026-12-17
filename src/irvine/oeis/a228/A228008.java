package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.base.DivisiblePrefixes;

/**
 * A228008 The smallest n-digit number whose first k digits are divisible by k^2 for k = 1..n.
 * @author Georg Fischer
 */
public class A228008 extends DivisiblePrefixes {

  /** Construct the sequence. */
  public A228008() {
    super(k -> Z.valueOf(k * k), Mode.MIN);
  }
}
