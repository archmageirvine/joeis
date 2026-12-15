package irvine.oeis.a100;

import irvine.math.function.Functions;
import irvine.oeis.SelectedPartCompositions;

/**
 * A100347
 * @author Gregory Morse
 */
public class A100347 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A100347() {
    super((n, k) -> Functions.GCD.i(n, k) == 1);
  }
}
