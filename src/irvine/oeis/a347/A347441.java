package irvine.oeis.a347;

import irvine.oeis.Combiner;

/**
 * A347441 Number of odd-length factorizations of n with integer alternating product.
 * @author Gregory Morse
 */
public class A347441 extends Combiner {

  /** Construct the sequence. */
  public A347441() {
    super(1, new A347437(), new A347438(), SUBTRACT);
  }
}
