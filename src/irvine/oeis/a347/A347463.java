package irvine.oeis.a347;

import irvine.oeis.Combiner;

/**
 * A347463 Number of ordered factorizations of n with integer alternating product.
 * @author Gregory Morse
 */
public class A347463 extends Combiner {

  /** Construct the sequence. */
  public A347463() {
    super(1, new A347048(), new A347049(), ADD);
  }
}
