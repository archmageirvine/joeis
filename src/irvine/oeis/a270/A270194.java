package irvine.oeis.a270;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a005.A005843;
import irvine.oeis.a269.A269389;
import irvine.oeis.a269.A269399;

/**
 * A270194 Permutation of natural numbers: a(1) = 1, a(2n) = A269389(1+a(n)), a(2n+1) = A269399(a(n)).
 * @author Gregory Morse
 */
public class A270194 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A270194() {
    super(1, new A005843().skip(1), terms(new A269389().skip(1)), terms(new A269399()), Recurse.BOTH);
  }
}
