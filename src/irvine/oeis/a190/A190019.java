package irvine.oeis.a190;

import irvine.math.lattice.GridTriangleAngles;
import irvine.oeis.LambdaSequence;

/**
 * A190019 Number of acute triangles on an n X n grid (or geoboard).
 * @author Gregory Morse
 */
public class A190019 extends LambdaSequence {

  /** Construct the sequence. */
  public A190019() {
    super(1, new GridTriangleAngles(true)::count);
  }
}
