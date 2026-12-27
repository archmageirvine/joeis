package irvine.oeis.a178;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A178784 Let d be the vector of divisors of 100 sorted from largest to smallest, i.e., [100,50,25,20,10,5,4,2,1]. Then a(n) = 100/d(n) - 1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A178784 extends FiniteSequence {

  /** Construct the sequence. */
  public A178784() {
    super(1, FINITE, new Z[0]);
    for (int k = 1; k <= 100; ++k) {
      if (100 % k == 0) {
        add(Z.valueOf(k - 1));
      }
    }
  }
}
