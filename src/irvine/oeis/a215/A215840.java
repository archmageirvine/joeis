package irvine.oeis.a215;

import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.ExponentiationTrees;

/**
 * A215840 Tenth derivative of f_n at x=1, where f_n is the n-th of all functions that are representable as x^x^...^x with m&gt;=1 x's and parentheses inserted in all possible ways.
 * @author Gregory Morse
 */
public class A215840 extends LambdaSequence {

  /** Construct the sequence. */
  public A215840() {
    super(1, new ExponentiationTrees().row(10));
  }
}
