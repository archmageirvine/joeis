package irvine.oeis.a111;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a001.A001113;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A111034 Sum of squares of digits of e.
 * @author Gregory Morse
 */
public class A111034 extends PartialSumSequence {

  /** Construct the sequence. */
  public A111034() {
    super(1, new SimpleTransformSequence(new A001113(), d -> d.square()));
  }
}
