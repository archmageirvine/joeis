package irvine.oeis.a095;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a001.A001622;

/**
 * A095943 Differences between adjacent digits of golden ratio phi.
 * @author Gregory Morse
 */
public class A095943 extends DifferenceSequence {

  /** Construct the sequence. */
  public A095943() {
    super(1, new A001622());
  }
}
