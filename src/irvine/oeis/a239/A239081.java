package irvine.oeis.a239;

import irvine.oeis.BandedInvolution;
import irvine.oeis.triangle.ArraySelector;

/**
 * A239081 Number of self-inverse permutations p on [n] with displacement of elements restricted by 9: |p(i)-i| &lt;= 9.
 * @author Gregory Morse
 */
public class A239081 extends ArraySelector {

  /** Construct the sequence. */
  public A239081() {
    super(0, new BandedInvolution(), 0, n -> new int[] {n, 9});
  }
}
