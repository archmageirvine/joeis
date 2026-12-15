package irvine.oeis.a364;

import irvine.oeis.SelectedPartCompositions;

/**
 * A364526
 * @author Gregory Morse
 */
public class A364526 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A364526() {
    super((n, k) -> (long) k * k <= n);
  }
}
