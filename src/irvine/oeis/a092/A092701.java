package irvine.oeis.a092;

import irvine.oeis.DiskWallInvariants;
import irvine.oeis.LambdaSequence;

/**
 * A092701 Ooguri-Vafa invariants of disk degeneracies for brane III in the O(K) -&gt; P^1 x P^1 geometry.
 * @author Gregory Morse
 */
public class A092701 extends LambdaSequence {

  /** Construct the sequence. */
  public A092701() {
    super(0, n -> DiskWallInvariants.phaseIII(Math.toIntExact(n), 5, 1));
  }
}
