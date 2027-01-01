package irvine.oeis.a099;

import irvine.math.z.Z;
import irvine.oeis.a000.A000037;
import irvine.oeis.cons.SquareRootPeriod;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A099725 a(n) is the number of 1's in the period of the continued fraction of the square root of the n-th nonsquare integer.
 * @author Gregory Morse
 */
public class A099725 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A099725() {
    super(1, new A000037(), v -> Z.valueOf(SquareRootPeriod.count(v.longValueExact(), 1)));
  }
}
