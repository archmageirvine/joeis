package irvine.oeis.a378;

import irvine.math.z.Z;
import irvine.oeis.a000.A000041;
import irvine.oeis.a000.A000219;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A378854 a(n) is the number of solid (3D) partitions of n with 2 layers and second layer a plane partition of 2.
 * @author Gregory Morse
 */
public class A378854 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A378854() {
    super(4, (n, s) -> Z.valueOf(3).multiply(s[1].a(n - 2).subtract(s[0].a(n - 2))),
      source(0, new A000041()), source(0, new A000219()));
  }
}
