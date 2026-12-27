package irvine.oeis.a216;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A216869 The smallest non-constant arithmetic progression of integer squares of maximal length three.
 * @author Georg Fischer, Gregory Morse
 */
public class A216869 extends FiniteSequence {

  /** Construct the sequence. */
  public A216869() {
    super(1, FINITE, new Z[0]);
    for (int b = 2; ; ++b) {
      for (int a = 1; a < b; ++a) {
        final int c = 2 * b * b - a * a;
        if (Z.valueOf(c).isSquare()) {
          add(Z.valueOf(a * a));
          add(Z.valueOf(b * b));
          add(Z.valueOf(c));
          return;
        }
      }
    }
  }
}
