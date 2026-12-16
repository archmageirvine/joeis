package irvine.oeis.a300;

import irvine.oeis.SelectedPartCompositions;

/**
 * A300702 Number of compositions (ordered partitions) of n into parts that do not divide n.
 * @author Gregory Morse
 */
public class A300702 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A300702() {
    super((n, k) -> n % k != 0);
  }
}
