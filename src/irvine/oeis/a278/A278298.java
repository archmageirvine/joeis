package irvine.oeis.a278;

import irvine.oeis.gf.RestrictedPartitionSumSequence;

/**
 * A278298 Expansion of ((sqrt(2);x)_inf + (-sqrt(2);x)_inf - 2)/4, where(a;q)_inf is the q-Pochhammer symbol.
 * @author Gregory Morse
 */
public class A278298 extends RestrictedPartitionSumSequence {

  /** Construct the sequence. */
  public A278298() {
    super(1, true, 2, k -> quadraticWeight(k, 2, false, 1, -2));
  }
}
