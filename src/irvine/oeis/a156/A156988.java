package irvine.oeis.a156;

import irvine.oeis.DirectSequence;
import irvine.oeis.a064.A064413;
import irvine.oeis.a090.A090822;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A156988 Gisjwitj's sequence at EKG positions.
 * @author Gregory Morse
 */
public class A156988 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A156988() {
    super(1, DirectSequence.create(new A090822()), new A064413());
  }
}
