package irvine.oeis.a061;

import irvine.oeis.DiskWallInvariants;
import irvine.oeis.LambdaSequence;

/**
 * A061627 Disk domain wall degeneracies for brane I in the O(K) -&gt; P^1 X P^1 geometry.
 * @author Gregory Morse
 */
public class A061627 extends LambdaSequence {

  /** Construct the sequence. */
  public A061627() {
    super(0, n -> DiskWallInvariants.phaseI(Math.toIntExact(n), 5, 6));
  }
}
