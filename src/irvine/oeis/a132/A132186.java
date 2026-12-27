package irvine.oeis.a132;

import irvine.oeis.a296.A296548;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A132186 Number of idempotent n X n matrices over GF(2); also number of diagonalizable n X n matrices over GF(2).
 * @author Gregory Morse
 */
public class A132186 extends RowSumSequence {

  /** Construct the sequence. */
  public A132186() {
    super(new A296548());
  }
}
