package irvine.oeis.a061;

import irvine.oeis.DiskWallInvariants;
import irvine.oeis.LambdaSequence;

/**
 * A061612 Ooguri-Vafa invariants of disk domain wall degeneracies for brane I in the O(K) -&gt; P^1 X P^1 geometry.
 * @author Gregory Morse
 */
public class A061612 extends LambdaSequence {

  /** Construct the sequence. */
  public A061612() {
    super(0, n -> DiskWallInvariants.phaseI(Math.toIntExact(n), 2, 3));
  }
}
