package irvine.oeis.a337;

import irvine.oeis.FixedSubsetSums;
import irvine.oeis.a005.A005101;

/**
 * A337934 Sums of two distinct abundant numbers.
 * @author Gregory Morse
 */
public class A337934 extends FixedSubsetSums {

  /** Construct the sequence. */
  public A337934() {
    super(1, new A005101(), 2);
  }
}
