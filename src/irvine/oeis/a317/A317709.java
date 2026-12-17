package irvine.oeis.a317;

import irvine.oeis.MatulaBranchSequence;

/**
 * A317709 Aperiodic relatively prime tree numbers. Matula-Goebel numbers of aperiodic relatively prime trees.
 * @author Gregory Morse
 */
public class A317709 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A317709() {
    super(v -> aperiodic(v) && (v.outdegree() <= 1 || coprime(v)));
  }
}
