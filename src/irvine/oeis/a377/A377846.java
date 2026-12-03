package irvine.oeis.a377;

import irvine.factor.util.PowerfulNumberUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A377846 Powerful numbers that are not divisible by the cubes of more than one distinct prime.
 * @author Gregory Morse
 */
public class A377846 extends FilterSequence {

  /** Construct the sequence. */
  public A377846() {
    super(1, new A001694(), n -> PowerfulNumberUtils.countExponents(n, e -> e >= 3) <= 1);
  }
}
