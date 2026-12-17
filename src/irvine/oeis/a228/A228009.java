package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.base.DivisiblePrefixes;

/**
 * A228009 The number of n-digit numbers whose first k digits are divisible by k^2 for k = 1..n.
 * @author Georg Fischer
 */
public class A228009 extends DivisiblePrefixes {

  /** Construct the sequence. */
  public A228009() {
    super(k -> Z.valueOf(k * k), Mode.COUNT);
  }
}
