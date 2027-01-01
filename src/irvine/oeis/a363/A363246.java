package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002113;

/**
 * A363246 Base-10 palindromes whose arithmetic derivative is also a base-10 palindrome.
 * @author Gregory Morse
 */
public class A363246 extends FilterSequence {

  /** Construct the sequence. */
  public A363246() {
    super(1, new A002113(), n -> Predicates.PALINDROME.is(Functions.ARD.z(n)));
  }
}
