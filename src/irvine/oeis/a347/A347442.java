package irvine.oeis.a347;

import irvine.oeis.Combiner;

/**
 * A347442 Number of factorizations of n with integer reverse-alternating product.
 * @author Gregory Morse
 */
public class A347442 extends Combiner {

  /** Construct the sequence. */
  public A347442() {
    super(1, new A347441(), new A347439(), ADD);
  }
}
