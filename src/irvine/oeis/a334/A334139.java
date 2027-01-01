package irvine.oeis.a334;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A334139 Numbers that are equal to the LCM of their palindromic divisors.
 * @author Gregory Morse
 */
public class A334139 extends FilterSequence {

  /** Construct the sequence. */
  public A334139() {
    super(1, new A000027(), n -> {
      Z lcm = Z.ONE;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (Predicates.PALINDROME.is(d)) {
          lcm = lcm.lcm(d);
        }
      }
      return lcm.equals(n);
    });
  }
}
