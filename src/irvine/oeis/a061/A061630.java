package irvine.oeis.a061;

import irvine.oeis.DiskWallInvariants;
import irvine.oeis.LambdaSequence;

/**
 * A061630 Ooguri-Vafa invariants of disk degeneracies with boundary class -3 in the O(K) -&gt; P^2 geometry (brane I or II).
 * I or II).
 * @author Gregory Morse
 */
public class A061630 extends LambdaSequence {

  /** Construct the sequence. */
  public A061630() {
    super(0, n -> DiskWallInvariants.projectivePlane(Math.toIntExact(n), -3));
  }
}
