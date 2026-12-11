package irvine.oeis.a190;

import irvine.math.lattice.GridTriangleBoxes.Congruences;
import irvine.math.lattice.GridTriangleBoxes.Congruences.Kind;
import irvine.oeis.LambdaSequence;

/**
 * A190021 Number of acute triangles, distinct up to congruence, on an n X n grid (or geoboard).
 * @author Gregory Morse
 */
public class A190021 extends LambdaSequence {

  /** Construct the sequence. */
  public A190021() {
    super(1, new Congruences(Kind.ACUTE)::count);
  }
}
