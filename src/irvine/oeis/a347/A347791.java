package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.oeis.InventorySequence;

/**
 * A347791 Inventory sequence using prime divisors (with multiplicity): Record the number of terms thus far which are divisible by every prime, then the number of terms thus far not divisible by any prime, then the number divisible (once) by a single prime, then 2 (including with multiplicity), then 3 etc until a zero is recorded. Repeat after every zero term.
 * @author Gregory Morse
 */
public class A347791 extends InventorySequence {

  /** Construct the sequence. */
  public A347791() {
    super(0, k -> k == 0 ? 0 : 1 + Functions.BIG_OMEGA.i(k), true, false);
  }
}
