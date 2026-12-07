package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122308 Row 5 of A122284.
 * @author Gregory Morse
 */
public class A122308 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122308() {
    super(5, Traversal.NEPEED);
  }
}
