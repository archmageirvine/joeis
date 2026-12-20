package irvine.oeis.a112;

import irvine.oeis.a057.A057007;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A112614 Related to enumeration of branched orientable surface coverings over a non-orientable surface.
 * @author Georg Fischer
 */
public class A112614 extends AffineSubsequence {

  /** Construct the sequence. */
  public A112614() {
    super(1, new A057007(), 2, 0);
  }
}
