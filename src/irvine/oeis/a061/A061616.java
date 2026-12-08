package irvine.oeis.a061;

import irvine.oeis.DiskWallInvariants;
import irvine.oeis.LambdaSequence;

/**
 * A061616 Ooguri-Vafa invariants of disk domain wall degeneracies for brane I in the O(K) -&gt; P^1 X P^1 geometry.
 * @author Gregory Morse
 */
public class A061616 extends LambdaSequence {

  /** Construct the sequence. */
  public A061616() {
    super(0, n -> DiskWallInvariants.phaseI(Math.toIntExact(n), 2, 4));
  }
}
