package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.a381.A381805;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A382767 Smallest number k that is powerful but not a prime power that is also coprime to n.
 * @author Gregory Morse
 */
public class A382767 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A382767() {
    super(1, new A381805(), Z::square);
  }
}
