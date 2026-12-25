package irvine.oeis.a292;

import irvine.oeis.gf.RestrictedPartitionSumSequence;

/**
 * A292052 G.f.: Im((-i*x; x)_inf), where (a; q)_inf is the q-Pochhammer symbol, i = sqrt(-1).
 * @author Gregory Morse
 */
public class A292052 extends RestrictedPartitionSumSequence {

  /** Construct the sequence. */
  public A292052() {
    super(0, true, 1, k -> quadraticWeight(k, -1, false, 0, -1));
  }
}
