package irvine.oeis.a095;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a001.A001113;

/**
 * A095942 Differences between adjacent digits of e.
 * @author Gregory Morse
 */
public class A095942 extends DifferenceSequence {

  /** Construct the sequence. */
  public A095942() {
    super(1, new A001113());
  }
}
