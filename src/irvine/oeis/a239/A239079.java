package irvine.oeis.a239;

import irvine.oeis.BandedInvolution;
import irvine.oeis.triangle.ArraySelector;

/**
 * A239079 Number of self-inverse permutations p on [n] with displacement of elements restricted by 7: |p(i)-i| &lt;= 7.
 * @author Gregory Morse
 */
public class A239079 extends ArraySelector {

  /** Construct the sequence. */
  public A239079() {
    super(0, new BandedInvolution(), 0, n -> new int[] {n, 7});
  }
}
