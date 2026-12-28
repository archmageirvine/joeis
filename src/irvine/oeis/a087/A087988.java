package irvine.oeis.a087;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002113;

/**
 * A087988 Palindromic numbers whose squares and cubes are equally palindromic.
 * @author Sean A. Irvine
 */
public class A087988 extends FilterSequence {

  /** Construct the sequence. */
  public A087988() {
    super(1, new A002113(), p -> Predicates.PALINDROME.is(p.square()) && Predicates.PALINDROME.is(p.pow(3)));
  }
}

