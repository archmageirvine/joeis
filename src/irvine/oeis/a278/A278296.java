package irvine.oeis.a278;

import irvine.oeis.gf.RestrictedPartitionSumSequence;

/**
 * A278296 Expansion of ((sqrt(2)-1)*(-sqrt(2);x)_inf - (sqrt(2)+1)*(sqrt(2);x)_inf)/2, where (a;q)_inf is the q-Pochhammer symbol.
 * @author Gregory Morse
 */
public class A278296 extends RestrictedPartitionSumSequence {

  /** Construct the sequence. */
  public A278296() {
    super(0, true, 1, k -> quadraticWeight(k, 2, false, 1, 0));
  }
}
