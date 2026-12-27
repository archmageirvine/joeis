package irvine.oeis.a336;

import irvine.math.z.Z;
import irvine.oeis.PartialProductSequence;
import irvine.oeis.a001.A001969;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A336743 a(n) is the product of the first n positive evil numbers.
 * @author Gregory Morse
 */
public class A336743 extends PartialProductSequence {

  /** Construct the sequence. */
  public A336743() {
    super(0, new SingleTransformSequence(1, (a, n) -> a.isZero() ? Z.ONE : a, new A001969()));
  }
}
