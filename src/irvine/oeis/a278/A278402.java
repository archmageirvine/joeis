package irvine.oeis.a278;

import irvine.oeis.gf.RestrictedPartitionSumSequence;

/**
 * A278402 G.f.: Im(2/(i; x)_inf), where (a; q)_inf is the q-Pochhammer symbol, i = sqrt(-1).
 * @author Gregory Morse
 */
public class A278402 extends RestrictedPartitionSumSequence {

  /** Construct the sequence. */
  public A278402() {
    super(0, false, 1, k -> quadraticWeight(k, -1, true, 1, 1));
  }
}
