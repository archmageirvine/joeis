package irvine.oeis.a104;

import irvine.oeis.triangle.Inverse;

/**
 * A104030 Matrix inverse, read by rows, of triangle A104029, which forms the pairwise sums of trinomial coefficients.
 * @author Gregory Morse
 */
public class A104030 extends Inverse {

  /** Construct the sequence. */
  public A104030() {
    super(0, new A104029());
  }
}
