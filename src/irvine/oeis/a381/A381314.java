package irvine.oeis.a381;

import irvine.factor.util.PowerfulNumberUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A381314 Powerful numbers that have a single exponent in their prime factorization that equals 2.
 * @author Gregory Morse
 */
public class A381314 extends FilterSequence {

  /** Construct the sequence. */
  public A381314() {
    super(1, new A001694(), n -> PowerfulNumberUtils.countExponents(n, e -> e == 2) == 1);
  }
}
