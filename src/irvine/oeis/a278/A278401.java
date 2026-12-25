package irvine.oeis.a278;

import irvine.oeis.gf.RestrictedPartitionSumSequence;

/**
 * A278401 G.f.: Re(2/(i; x)_inf), where (a; q)_inf is the q-Pochhammer symbol, i = sqrt(-1).
 * @author Gregory Morse
 */
public class A278401 extends RestrictedPartitionSumSequence {

  /** Construct the sequence. */
  public A278401() {
    super(0, false, 1, k -> quadraticWeight(k, -1, true, 1, -1));
  }
}
