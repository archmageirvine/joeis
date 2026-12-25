package irvine.oeis.a292;

import irvine.oeis.gf.RestrictedPartitionSumSequence;

/**
 * A292042 G.f.: Re((i*x; x)_inf), where (a; q)_inf is the q-Pochhammer symbol, i = sqrt(-1).
 * @author Gregory Morse
 */
public class A292042 extends RestrictedPartitionSumSequence {

  /** Construct the sequence. */
  public A292042() {
    super(0, true, 1, k -> quadraticWeight(k, -1, false, 1, 0));
  }
}
