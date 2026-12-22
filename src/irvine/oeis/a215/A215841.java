package irvine.oeis.a215;

import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.ExponentiationTrees;

/**
 * A215841 Second derivative of f_n at x=1, where f_n is the n-th of all functions that are representable as x^x^...^x with m&gt;=1 x's and parentheses inserted in all possible ways.
 * @author Gregory Morse
 */
public class A215841 extends LambdaSequence {

  /** Construct the sequence. */
  public A215841() {
    super(1, new ExponentiationTrees().row(2));
  }
}
