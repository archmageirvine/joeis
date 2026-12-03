package irvine.oeis.a317;

import irvine.factor.util.PowerfulNumberUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A317102 Powerful numbers whose distinct prime multiplicities are pairwise indivisible.
 * @author Gregory Morse
 */
public class A317102 extends FilterSequence {

  /** Construct the sequence. */
  public A317102() {
    super(1, new A001694(), PowerfulNumberUtils::incomparableExponents);
  }
}
