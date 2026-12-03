package irvine.oeis.a370;

import irvine.oeis.DirectSequence;
import irvine.oeis.a057.A057521;
import irvine.oeis.a332.A332880;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A370783 a(n) is the numerator of the sum of the reciprocals of the squarefree divisors of the powerful part of n.
 * @author Gregory Morse
 */
public class A370783 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A370783() {
    super(1, DirectSequence.create(new A332880()), new A057521());
  }
}
