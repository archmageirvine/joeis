package irvine.oeis.a170;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A170882 First differences of "corner" sequence associated with A161644 and A161645.
 * @author Gregory Morse
 */
public class A170882 extends DifferenceSequence {

  /** Construct the sequence. */
  public A170882() {
    super(0, new PrependSequence(new A170883(), 0));
  }
}
