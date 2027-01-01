package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A359344 Largest pandigital square with n digits.
 * @author Gregory Morse
 */
public class A359344 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A359344() {
    super(10, new A359345(), Z::square);
  }
}
