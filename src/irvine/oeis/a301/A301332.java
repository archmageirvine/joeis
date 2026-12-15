package irvine.oeis.a301;

import irvine.math.function.Functions;
import irvine.oeis.SelectedPartCompositions;

/**
 * A301332
 * @author Gregory Morse
 */
public class A301332 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A301332() {
    super((n, k) -> Functions.OMEGA.i(n) == Functions.OMEGA.i(k));
  }
}
