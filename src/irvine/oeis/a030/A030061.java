package irvine.oeis.a030;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a014.A014488;

/**
 * A030061 Weight distribution of [ 17,8,8 ] code over GF(4).
 * @author Georg Fischer
 */
public class A030061 extends FiniteSequence {

  /** Construct the sequence. */
  public A030061() {
    super(0, FINITE, new Z[0]);
    // Puncturing an even-weight word preserves parity exactly when the deleted coordinate is zero.
    final A014488 punctured = new A014488();
    for (int w = 0; w <= 16; w += 2) {
      add(punctured.a(w));
    }
  }
}
