package irvine.oeis.a278;

import irvine.oeis.gf.RestrictedPartitionSumSequence;

/**
 * A278400 G.f.: Im((i; x)_inf), where (a; q)_inf is the q-Pochhammer symbol, i = sqrt(-1).
 * @author Gregory Morse
 */
public class A278400 extends RestrictedPartitionSumSequence {

  /** Construct the sequence. */
  public A278400() {
    super(0, true, 1, k -> quadraticWeight(k, -1, false, -1, 1));
  }
}
