package irvine.oeis.a332;

import irvine.oeis.a102.A102476;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A332802 a(n) is the smallest q such that the number of nonnegative k &lt;= q, possessing the property that k + k*q - q is a square, is equal to 2^n.
 * @author Gregory Morse
 */
public class A332802 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A332802() {
    super(0, new A102476(), v -> v.subtract(1));
  }
}
