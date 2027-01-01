package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A346089 a(n) = n divided by the smallest divisor d of n for which A002034(d) = A002034(n), where A002034(n) is the smallest positive integer k such that k! is a multiple of n.
 * @author Gregory Morse
 */
public class A346089 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A346089() {
    super(1, new A346088(), (n, d) -> Z.valueOf(n).divide(d));
  }
}
