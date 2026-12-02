package irvine.oeis.a239;

import irvine.oeis.BandedInvolution;
import irvine.oeis.triangle.ArraySelector;

/**
 * A239078 Number of self-inverse permutations p on [n] with displacement of elements restricted by 6: |p(i)-i| &lt;= 6.
 * @author Gregory Morse
 */
public class A239078 extends ArraySelector {

  /** Construct the sequence. */
  public A239078() {
    super(0, new BandedInvolution(), 0, n -> new int[] {n, 6});
  }
}
