package irvine.oeis.a161;

import irvine.oeis.DirectSequence;
import irvine.oeis.a030.A030101;
import irvine.oeis.a162.A162742;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A161955 TITO2(n): The operation A161594 in binary, digit-reversals carried out in base 2.
 * @author Gregory Morse
 */
public class A161955 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A161955() {
    super(1, DirectSequence.create(new A030101()), new A162742());
  }
}
