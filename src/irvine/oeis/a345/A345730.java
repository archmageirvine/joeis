package irvine.oeis.a345;

import irvine.math.function.Functions;
import irvine.oeis.InventorySequence;

/**
 * A345730 Variation on the Inventory Sequence A342585: record the number of occurrences of previous terms with an incrementing number of given divisors until 0 is recorded, then restart the divisor count from 0. See the Comments.
 * incrementing number of given divisors until 0 is recorded, then restart the divisor count from 0. See the
 * Comments.
 * @author Gregory Morse
 */
public class A345730 extends InventorySequence {

  /** Construct the sequence. */
  public A345730() {
    super(0, k -> k == 0 ? 0 : Functions.SIGMA0.i(k), true, false);
  }
}
