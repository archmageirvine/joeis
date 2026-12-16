package irvine.oeis.a364;

import irvine.oeis.SelectedPartCompositions;

/**
 * A364526 Number of compositions (ordered partitions) of n into parts not greater than sqrt(n).
 * @author Gregory Morse
 */
public class A364526 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A364526() {
    super((n, k) -> (long) k * k <= n);
  }
}
