package irvine.oeis.a368;

import irvine.oeis.base.BinaryIndexSubsets;

/**
 * A368533 Numbers whose binary indices are all squarefree.
 * @author Gregory Morse
 */
public class A368533 extends BinaryIndexSubsets {

  /** Construct the sequence. */
  public A368533() {
    super(1, Type.SQUAREFREE, true);
  }
}
