package irvine.oeis.a202;

import irvine.math.predicate.Predicates;
import irvine.oeis.base.RightTruncatableNumbers;

/**
 * A202278 Right-truncatable Fibonacci numbers: every prefix is Fibonacci number.
 * @author Georg Fischer
 */
public class A202278 extends RightTruncatableNumbers {

  /** Construct the sequence. */
  public A202278() {
    super(10, Predicates.FIBONACCI::is);
  }
}
