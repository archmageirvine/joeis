package irvine.oeis.a300;

import irvine.oeis.SelectedPartCompositions;

/**
 * A300702
 * @author Gregory Morse
 */
public class A300702 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A300702() {
    super((n, k) -> n % k != 0);
  }
}
