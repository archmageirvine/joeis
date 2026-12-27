package irvine.oeis.a085;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A085699 Smallest multiple of n such that a(n) + a(n-1) is an n-th power.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A085699 extends FiniteSequence {

  /** Construct the sequence. */
  public A085699() {
    super(1, FINITE, 1);
    Z t = Z.ONE;
    for (int n = 2; ; ++n) {
      // The first n bases with k^n > t cover all residues modulo n.
      Z k = t.root(n);
      Z next;
      int left = n;
      do {
        if (--left < 0) {
          return;
        }
        k = k.add(1);
        next = k.pow(n).subtract(t);
      } while (next.mod(n) != 0);
      add(next);
      t = next;
    }
  }
}
