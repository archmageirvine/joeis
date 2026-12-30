package irvine.oeis.a220;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A220698 Indices of triangular numbers generated in A224218.
 * @author Gregory Morse
 */
public class A220698 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A220698() {
    super(1, new A220689(), k -> k.multiply(8).add(1).sqrt().divide2());
  }
}
