package irvine.oeis.a382;

import irvine.oeis.FilterPositionSequence;

/**
 * A382879 Positions of 0 in A382857 (permutations of prime indices with equal run-lengths).
 * @author Gregory Morse
 */
public class A382879 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A382879() {
    super(1, 1, new A382857().skip(1), t -> t.isZero());
  }
}
