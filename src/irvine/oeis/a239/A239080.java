package irvine.oeis.a239;

import irvine.oeis.BandedInvolution;
import irvine.oeis.triangle.ArraySelector;

/**
 * A239080 Number of self-inverse permutations p on [n] with displacement of elements restricted by 8: |p(i)-i| &lt;= 8.
 * @author Gregory Morse
 */
public class A239080 extends ArraySelector {

  /** Construct the sequence. */
  public A239080() {
    super(0, new BandedInvolution(), 0, n -> new int[] {n, 8});
  }
}
