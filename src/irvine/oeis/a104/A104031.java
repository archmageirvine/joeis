package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.FilterIndexSequence;

/**
 * A104031 Column 1 of triangle A104030, which is the matrix inverse of the triangle of pairwise sums of trinomial coefficients.
 * @author Gregory Morse
 */
public class A104031 extends FilterIndexSequence {

  /** Construct the sequence. */
  public A104031() {
    super(0, new A104030(), 1, n -> Z.valueOf((long) n * (n + 1) / 2 + 1));
  }
}
