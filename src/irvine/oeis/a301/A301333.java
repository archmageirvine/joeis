package irvine.oeis.a301;

import irvine.math.function.Functions;
import irvine.oeis.SelectedPartCompositions;

/**
 * A301333
 * @author Gregory Morse
 */
public class A301333 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A301333() {
    super((n, k) -> Functions.BIG_OMEGA.i(n) == Functions.BIG_OMEGA.i(k));
  }
}
