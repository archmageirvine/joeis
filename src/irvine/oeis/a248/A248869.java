package irvine.oeis.a248;

import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.BoundedRootedTrees;

/**
 * A248869 Satisfies Sum_{n&gt;=0} a(n)*x^n = x * Product_{n&gt;=0} (1 + x^n + x^(2*n))^a(n).
 * @author Gregory Morse
 */
public class A248869 extends LambdaSequence {

  /** Construct the sequence. */
  public A248869() {
    this(new BoundedRootedTrees(2));
  }

  private A248869(final BoundedRootedTrees trees) {
    super(0, trees::count);
  }
}
