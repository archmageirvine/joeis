package irvine.oeis.a357;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a001.A001615;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A357817 Partial alternating sums of the Dedekind psi function (A001615): a(n) = Sum_{k=1..n} (-1)^(k+1) * psi(k).
 * @author Gregory Morse
 */
public class A357817 extends PartialSumSequence {

  /** Construct the sequence. */
  public A357817() {
    super(1, new SimpleTransformSequence(1, new A001615(), (n, v) -> (n & 1) == 0 ? v.negate() : v));
  }
}
