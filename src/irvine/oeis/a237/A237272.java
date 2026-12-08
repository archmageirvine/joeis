package irvine.oeis.a237;

import irvine.oeis.Combiner;
import irvine.oeis.a056.A056823;

/**
 * A237272 Number of overcompositions of n that contain at least two parts in increasing order and that contain at least one overlined part.
 * least one overlined part.
 * @author Gregory Morse
 */
public class A237272 extends Combiner {

  /** Construct the sequence. */
  public A237272() {
    super(0, new A237045(), new A056823(), SUBTRACT);
  }
}
