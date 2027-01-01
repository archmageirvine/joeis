package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A359342 Least pandigital square with n digits.
 * @author Gregory Morse
 */
public class A359342 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A359342() {
    super(10, new A359343(), Z::square);
  }
}
