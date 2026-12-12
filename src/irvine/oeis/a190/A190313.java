package irvine.oeis.a190;

import irvine.math.lattice.GridTriangleBoxes.Congruences;
import irvine.math.lattice.GridTriangleBoxes.Congruences.Kind;
import irvine.oeis.LambdaSequence;

/**
 * A190313 Number of scalene triangles, distinct up to congruence, on an n X n grid (or geoboard).
 * @author Gregory Morse
 */
public class A190313 extends LambdaSequence {

  /** Construct the sequence. */
  public A190313() {
    super(1, new Congruences(Kind.SCALENE)::count);
  }
}
