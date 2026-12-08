package irvine.oeis.a092;

import irvine.oeis.DiskWallInvariants;
import irvine.oeis.LambdaSequence;

/**
 * A092717 Ooguri-Vafa invariants of disk degeneracies for brane III in the O(K) -&gt; P^1 X P^1 geometry.
 * @author Gregory Morse
 */
public class A092717 extends LambdaSequence {

  /** Construct the sequence. */
  public A092717() {
    super(0, n -> DiskWallInvariants.phaseIII(Math.toIntExact(n) - 1, 5, 4));
  }
}
