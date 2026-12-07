package irvine.oeis.a290;

import irvine.oeis.a065.A065120;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A290255 Number of 0's following directly the first 1 in the binary representation of n.
 * @author Gregory Morse
 */
public class A290255 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A290255() {
    super(1, new A065120().skip(1), u -> u.subtract(1));
  }
}
