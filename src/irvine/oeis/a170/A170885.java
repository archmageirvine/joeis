package irvine.oeis.a170;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A170885 First differences of A170884.
 * @author Gregory Morse
 */
public class A170885 extends DifferenceSequence {

  /** Construct the sequence. */
  public A170885() {
    super(0, new PrependSequence(new A170884(), 0));
  }
}
