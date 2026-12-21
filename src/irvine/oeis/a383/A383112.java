package irvine.oeis.a383;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a382.A382857;

/**
 * A383112 Numbers whose multiset of prime indices has exactly one permutation with all equal run-lengths.
 * @author Gregory Morse
 */
public class A383112 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A383112() {
    super(1, 1, new A382857().skip(1), t -> t.isOne());
  }
}
