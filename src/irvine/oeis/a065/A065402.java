package irvine.oeis.a065;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A065402 Number of normal play partisan games born on day n.
 * @author Gregory Morse
 */
public class A065402 extends DifferenceSequence {

  /** Construct the sequence. */
  public A065402() {
    super(0, new PrependSequence(new A065401(), 0));
  }
}
