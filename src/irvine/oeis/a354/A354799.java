package irvine.oeis.a354;

import irvine.factor.util.PowerfulNumberUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A354799 Integers m in A001694 such that 3 | d(m^2), where d(n) = A000005(n).
 * @author Gregory Morse
 */
public class A354799 extends FilterSequence {

  /** Construct the sequence. */
  public A354799() {
    super(1, new A001694(), n -> PowerfulNumberUtils.countExponents(n, e -> e % 3 == 1) > 0);
  }
}
