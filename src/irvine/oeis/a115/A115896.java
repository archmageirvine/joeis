package irvine.oeis.a115;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A115896 Numbers k such that k + phi(k) is a palindrome.
 * @author Gregory Morse
 */
public class A115896 extends FilterSequence {

  /** Construct the sequence. */
  public A115896() {
    super(1, new A000027(), n -> Predicates.PALINDROME.is(n.add(Functions.PHI.z(n))));
  }
}
