package irvine.oeis.a176;

import irvine.oeis.FixedSubsetSums;
import irvine.oeis.a000.A000583;

/**
 * A176197 Sum of 4 distinct nonzero fourth powers.
 * @author Gregory Morse
 */
public class A176197 extends FixedSubsetSums {

  /** Construct the sequence. */
  public A176197() {
    super(1, new A000583().skip(1), 4);
  }
}
