package irvine.oeis.a292;

import irvine.oeis.gf.RestrictedPartitionSumSequence;

/**
 * A292137 G.f.: Im(1/(i*x; x)_inf), where (a; q)_inf is the q-Pochhammer symbol, i = sqrt(-1).
 * @author Gregory Morse
 */
public class A292137 extends RestrictedPartitionSumSequence {

  /** Construct the sequence. */
  public A292137() {
    super(0, false, 1, k -> quadraticWeight(k, -1, true, 0, 1));
  }
}
