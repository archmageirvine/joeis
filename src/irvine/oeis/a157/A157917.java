package irvine.oeis.a157;

import irvine.oeis.DirectSequence;
import irvine.oeis.a017.A017377;
import irvine.oeis.a064.A064413;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A157917 A decimation of the EKG sequence: A064413(10n+9).
 * @author Gregory Morse
 */
public class A157917 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A157917() {
    super(0, DirectSequence.create(new A064413()), new A017377());
  }
}
