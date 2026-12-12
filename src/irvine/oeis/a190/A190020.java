package irvine.oeis.a190;

import irvine.math.lattice.GridTriangleAngles;
import irvine.oeis.LambdaSequence;

/**
 * A190020 Number of obtuse triangles on an n X n grid (or geoboard).
 * @author Gregory Morse
 */
public class A190020 extends LambdaSequence {

  /** Construct the sequence. */
  public A190020() {
    super(1, new GridTriangleAngles(false)::count);
  }
}
