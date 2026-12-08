package irvine.oeis.a170;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A170875 First differences of A170876.
 * @author Gregory Morse
 */
public class A170875 extends DifferenceSequence {

  /** Construct the sequence. */
  public A170875() {
    super(0, new PrependSequence(new A170876(), 0));
  }
}
