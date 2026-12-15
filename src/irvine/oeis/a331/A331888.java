package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.oeis.SelectedPartCompositions;

/**
 * A331888
 * @author Gregory Morse
 */
public class A331888 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A331888() {
    super((n, k) -> Functions.GCD.i(n, k) > 1);
  }
}
