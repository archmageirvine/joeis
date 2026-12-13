package irvine.oeis.a361;

import irvine.oeis.base.BinaryRunPermutationSequence;

/**
 * A361478 Irregular table T(n, k), n &gt;= 0, k = 1..A361477(n), read by rows; the n-th row lists the integers whose binary expansions have the same multiset of run-lengths as that of n.
 * @author Gregory Morse
 */
public class A361478 extends BinaryRunPermutationSequence {

  /** Construct the sequence. */
  public A361478() {
    super(0, Mode.TABLE);
  }
}
