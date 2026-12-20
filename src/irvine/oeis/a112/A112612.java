package irvine.oeis.a112;

import irvine.oeis.a057.A057005;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A112612 Related to enumeration of branched orientable surface coverings over a non-orientable surface.
 * @author Georg Fischer
 */
public class A112612 extends AffineSubsequence {

  /** Construct the sequence. */
  public A112612() {
    super(1, new A057005(), 2, 0);
  }
}
