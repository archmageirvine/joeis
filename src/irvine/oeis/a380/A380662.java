package irvine.oeis.a380;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a191.A191610;

/**
 * A380662 Numbers m such that Sum_{k&gt;=0} floor(m/5^k) is prime.
 * @author Gregory Morse
 */
public class A380662 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A380662() {
    super(1, 0, new A191610(), (k, v) -> v.isProbablePrime());
  }
}
