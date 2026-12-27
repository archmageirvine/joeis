package irvine.oeis.a203;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A203070 Smallest positive multiple of n that is palindromic in base 3, ignoring trailing zeros.
 * @author Gregory Morse
 */
public class A203070 extends LambdaSequence {

  /** Construct the sequence. */
  public A203070() {
    super(1, n -> {
      Z m = Z.valueOf(n);
      while (true) {
        Z t = m;
        while (t.mod(3) == 0) {
          t = t.divide(3);
        }
        if (Predicates.PALINDROME.is(3, t)) {
          return m;
        }
        m = m.add(n);
      }
    });
  }
}
