package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A116044 n+phi(n)+phi(phi(n)) is a palindrome.
 * @author Gregory Morse
 */
public class A116044 extends FilterSequence {

  /** Construct the sequence. */
  public A116044() {
    super(1, new A000027(), n -> Predicates.PALINDROME.is(n.add(Functions.PHI.z(n)).add(Functions.PHI.z(Functions.PHI.z(n)))));
  }
}
