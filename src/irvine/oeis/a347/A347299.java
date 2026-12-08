package irvine.oeis.a347;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a343.A343880;

/**
 * A347299 Lengths of successive rows when the Inventory Sequence A342585 is written as a triangle.
 * @author Gregory Morse
 */
public class A347299 extends PrependSequence {

  /** Construct the sequence. */
  public A347299() {
    super(1, new DifferenceSequence(new A343880()), 1);
  }
}
