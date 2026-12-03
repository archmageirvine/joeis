package irvine.oeis.a378;

import irvine.oeis.a246.A246547;
import irvine.oeis.a286.A286708;
import irvine.oeis.transform.IntervalCountSequence;

/**
 * A378699 Number of proper prime powers between powerful numbers that are not prime powers.
 * @author Gregory Morse
 */
public class A378699 extends IntervalCountSequence {

  /** Construct the sequence. */
  public A378699() {
    super(1, new A286708().prepend(1), new A246547(), false);
  }
}
