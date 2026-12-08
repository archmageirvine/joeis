package irvine.oeis.a393;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A393395 Number of permutations of length n sortable by a (2,2)-stack.
 * @author Gregory Morse
 */
public class A393395 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A393395() {
    super(0, "1 + reversion(x * (3 * x - 1) / ((x + 1) * (2 * x ^ 2 + 2 * x - 1)))");
  }
}
