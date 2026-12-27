package irvine.oeis.a141;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A141709 Least positive multiple of n which is palindromic in base 2, allowing for leading zeros (or: ignoring trailing zeros).
 * @author Gregory Morse
 */
public class A141709 extends LambdaSequence {

  /** Construct the sequence. */
  public A141709() {
    super(1, n -> {
      Z m = Z.valueOf(n);
      while (!Predicates.PALINDROME.is(2, m.makeOdd())) {
        m = m.add(n);
      }
      return m;
    });
  }
}
