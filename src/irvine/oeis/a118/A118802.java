package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A118802 Row squared sums of triangle A118801: a(n) = Sum_{k=0..n} A118801(n,k)^2.
 * @author Gregory Morse
 */
public class A118802 extends RowSumSequence {

  /** Construct the sequence. */
  public A118802() {
    super(0, new SimpleTransformSequence(0, new A118801(), Z::square));
  }
}
