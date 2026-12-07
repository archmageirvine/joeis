package irvine.oeis.a348;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a347.A347113;

/**
 * A348780 Partial sums of A347113.
 * @author Gregory Morse
 */
public class A348780 extends PartialSumSequence {

  /** Construct the sequence. */
  public A348780() {
    super(1, new A347113());
  }
}
