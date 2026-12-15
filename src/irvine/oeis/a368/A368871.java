package irvine.oeis.a368;

import irvine.oeis.SelectedPartCompositions;

/**
 * A368871
 * @author Gregory Morse
 */
public class A368871 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A368871() {
    super((n, k) -> (long) k * k <= n && (k & 1) != 0);
  }
}
