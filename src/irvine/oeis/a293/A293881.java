package irvine.oeis.a293;

import irvine.oeis.ShortChordExclusionSequence;

/**
 * A293881 Number T(n,k) of linear chord diagrams having n chords and minimal chord length k (or k=0 if n=0); triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A293881 extends ShortChordExclusionSequence {

  /** Construct the sequence. */
  public A293881() {
    super(0, 0, false, true);
  }
}
