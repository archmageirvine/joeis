package irvine.oeis.a393;

import irvine.oeis.PartialProductSequence;
import irvine.oeis.a390.A390314;

/**
 * A393437 Partial products of A390314.
 * @author Gregory Morse
 */
public class A393437 extends PartialProductSequence {

  /** Construct the sequence. */
  public A393437() {
    super(1, new A390314());
  }
}
