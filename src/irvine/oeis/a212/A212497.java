package irvine.oeis.a212;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A212497 A finite sequence (of length 12) in which every permutation of [1..4] is a substring.
 * @author Georg Fischer, Gregory Morse
 */
public class A212497 extends FiniteSequence {

  A212497(final int n) {
    super(1, FINITE, new Z[0]);
    add(Z.valueOf(n));
    // Move n left by one position in successive copies of 1,...,n.
    for (int k = n; k >= 3; --k) {
      for (int j = 1; j < n; ++j) {
        if (j == k) {
          add(Z.valueOf(n));
        }
        add(Z.valueOf(j));
      }
      if (k == n) {
        add(Z.valueOf(n));
      }
    }
    add(Z.ONE);
    add(Z.TWO);
    add(Z.valueOf(n));
  }

  /** Construct the sequence. */
  public A212497() {
    this(4);
  }
}
