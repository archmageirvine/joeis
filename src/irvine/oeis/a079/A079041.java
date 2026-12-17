package irvine.oeis.a079;

import irvine.math.z.Z;
import irvine.oeis.base.DivisiblePrefixes;

/**
 * A079041 Numbers n in which the first k digits of n form an integer divisible by k^3, for k = 1, 2, ..., m, where m is the number of digits in n.
 * @author Georg Fischer
 */
public class A079041 extends DivisiblePrefixes {

  /** Construct the sequence. */
  public A079041() {
    super(k -> Z.valueOf(k * k * k), Mode.ALL);
  }
}
