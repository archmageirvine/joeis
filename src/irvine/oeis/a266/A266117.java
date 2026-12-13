package irvine.oeis.a266;

import irvine.oeis.GreedyMultiplicationSequence;
import irvine.oeis.transform.FactorialBaseDigits;

/**
 * A266117
 * @author Gregory Morse
 */
public class A266117 extends GreedyMultiplicationSequence {

  /** Construct the sequence. */
  public A266117() {
    super((a, b) -> FactorialBaseDigits.maxMultiplicity(a.multiply(b)).isOne());
  }
}
