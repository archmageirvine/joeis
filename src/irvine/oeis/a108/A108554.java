package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.FilterIndexSequence;

/**
 * A108554 Main diagonal of square array A108553, in which row n equals the crystal ball sequence for D_n lattice.
 * @author Gregory Morse
 */
public class A108554 extends FilterIndexSequence {

  /** Construct the sequence. */
  public A108554() {
    super(0, new A108553(), 0, n -> Z.valueOf(2L * n * (n + 1)));
  }
}
