package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a388.A388078;

/**
 * A256300 Least prime p such that p+6^k is prime for all k=0,...,n.
 * @author Georg Fischer, Gregory Morse
 */
public class A256300 extends FiniteSequence {

  /** Construct the sequence. */
  public A256300() {
    super(0, FINITE, new Z[0]);
    // As in the PARI program, the exponents start at 1. Take the least prime
    // with an exact run length of n or more.
    final Z[] first = new A388078().getInitTerms();
    for (int k = first.length - 2; k >= 0; --k) {
      first[k] = first[k].min(first[k + 1]);
    }
    add(Z.TWO);
    for (final Z p : first) {
      add(p);
    }
  }
}
