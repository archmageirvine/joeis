package irvine.oeis.a351;

import irvine.oeis.a001.A001477;
import irvine.oeis.base.DigitRunEditSequence;

/**
 * A351868 In the decimal expansion of a number, replace each run of consecutive equal digits, say of k consecutive d's, by the decimal expansion of k*d.
 * @author Gregory Morse
 */
public class A351868 extends DigitRunEditSequence {

  /** Construct the sequence. */
  public A351868() {
    super(0, new A001477(), 10, (d, k) -> Long.toString((long) k * d));
  }
}
