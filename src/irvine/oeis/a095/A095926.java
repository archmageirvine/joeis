package irvine.oeis.a095;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001113;
import irvine.oeis.base.ConsecutiveConcatenation;

/**
 * A095926 Numbers formed from 10 consecutive digits of e whose digital sums are 49.
 * @author Gregory Morse
 */
public class A095926 extends FilterSequence {

  /** Construct the sequence. */
  public A095926() {
    super(1, new ConsecutiveConcatenation(1, new A001113(), 10, false), t -> Functions.DIGIT_SUM.i(t) == 49);
  }
}
