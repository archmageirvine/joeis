package irvine.oeis.a358;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;

/**
 * A358675 Numbers k such that for all nontrivial factorizations of k as x*y, the sum (x * y') + (x' * y) will generate at least one carry when the addition is done in the primorial base. Here n' stands for A003415(n), the arithmetic derivative of n.
 * generate at least one carry when the addition is done in the primorial base. Here n' stands for A003415(n), the
 * arithmetic derivative of n.
 * @author Gregory Morse
 */
public class A358675 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A358675() {
    super(1, 1, new A358235(), (n, v) -> n > 1 && !Predicates.PRIME.is(n) && v.isOne());
  }
}
