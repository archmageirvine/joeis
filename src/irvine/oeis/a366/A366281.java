package irvine.oeis.a366;

import irvine.oeis.DirectSequence;
import irvine.oeis.a057.A057889;
import irvine.oeis.a365.A365805;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A366281 a(n) = largest exponent m for which a representation of the form A366275(n) = k^m exists (for some k). a(0) = 0 by convention.
 * @author Gregory Morse
 */
public class A366281 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A366281() {
    super(0, DirectSequence.create(new A365805()), new A057889());
  }
}
