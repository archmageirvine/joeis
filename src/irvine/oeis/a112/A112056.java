package irvine.oeis.a112;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A112056 Odd numbers of the form 4n-1 for which Jacobi-first-non-one(4n-1) differs from Jacobi-first-non-one(4n+1).
 * @author Gregory Morse
 */
public class A112056 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A112056() {
    super(1, new A112054(), k -> k.multiply(4).subtract(1));
  }
}
