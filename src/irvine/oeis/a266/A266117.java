package irvine.oeis.a266;

import irvine.oeis.GreedyMultiplicationSequence;
import irvine.oeis.transform.FactorialBaseDigits;

/**
 * A266117 Lexicographically first injection of positive integers beginning with a(1)=1 such that a(n)*a(n+1) is a term of A265349; i.e., has no multiple occurrences of any nonzero digit when viewed in factorial base (A007623).
 * @author Gregory Morse
 */
public class A266117 extends GreedyMultiplicationSequence {

  /** Construct the sequence. */
  public A266117() {
    super((a, b) -> FactorialBaseDigits.maxMultiplicity(a.multiply(b)).isOne());
  }
}
