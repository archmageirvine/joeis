package irvine.oeis.a239;

import irvine.oeis.BandedInvolution;
import irvine.oeis.triangle.ArraySelector;

/**
 * A239082 Number of self-inverse permutations p on [n] with displacement of elements restricted by 10: |p(i)-i| &lt;= 10.
 * @author Gregory Morse
 */
public class A239082 extends ArraySelector {

  /** Construct the sequence. */
  public A239082() {
    super(0, new BandedInvolution(), 0, n -> new int[] {n, 10});
  }
}
