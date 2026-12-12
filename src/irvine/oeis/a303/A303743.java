package irvine.oeis.a303;

import irvine.oeis.a000.A000605;
import irvine.oeis.a016.A016755;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A303743 a(n) is a number of lattice points in 3D Cartesian grid between cube with edge length 2*n centered in origin and its inscribed sphere. Three pairs of the cube's faces are parallel to the planes XOY, XOZ, YOZ respectively.
 * @author Gregory Morse
 */
public class A303743 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A303743() {
    super(1, (n, s) -> s[1].a(n - 1).subtract(s[0].a(n)).add(6),
      source(0, new A000605()), source(0, new A016755()));
  }
}
