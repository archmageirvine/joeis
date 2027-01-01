package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A353217 Triangular numbers (A000217) with arithmetic derivative (A003415) a palindrome (A002113).
 * @author Gregory Morse
 */
public class A353217 extends FilterSequence {

  /** Construct the sequence. */
  public A353217() {
    super(1, new A000217(), n -> Predicates.PALINDROME.is(Functions.ARD.z(n)));
  }
}
