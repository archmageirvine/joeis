package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a381.A381035;

/**
 * A380535 Numbers such that the least significant nonzero digit in their primorial base representation (A049345) is greater than 1.
 * @author Gregory Morse
 */
public class A380535 extends FilterSequence {

  /** Construct the sequence. */
  public A380535() {
    super(1, new A000027(), n -> A381035.low(n).compareTo(Z.ONE) > 0);
  }
}
