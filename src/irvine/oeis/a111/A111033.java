package irvine.oeis.a111;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a000.A000796;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A111033 Sum of squares of first n digits of Pi.
 * @author Gregory Morse
 */
public class A111033 extends PartialSumSequence {

  /** Construct the sequence. */
  public A111033() {
    super(1, new SimpleTransformSequence(new A000796(), d -> d.square()));
  }
}
