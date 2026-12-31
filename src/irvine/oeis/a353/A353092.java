package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.oeis.InventorySequence;

/**
 * A353092 Inventory sequence counting prime factors. (See comment.).
 * @author Gregory Morse
 */
public class A353092 extends InventorySequence {

  /** Construct the sequence. */
  public A353092() {
    super(0, k -> k == 0 ? 0 : Functions.BIG_OMEGA.i(k), true, false);
  }
}
