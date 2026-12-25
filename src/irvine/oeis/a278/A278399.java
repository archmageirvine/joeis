package irvine.oeis.a278;

import irvine.oeis.gf.RestrictedPartitionSumSequence;

/**
 * A278399 G.f.: Re((i; x)_inf), where (a; q)_inf is the q-Pochhammer symbol, i = sqrt(-1).
 * @author Gregory Morse
 */
public class A278399 extends RestrictedPartitionSumSequence {

  /** Construct the sequence. */
  public A278399() {
    super(0, true, 1, k -> quadraticWeight(k, -1, false, 1, 1));
  }
}
