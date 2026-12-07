package irvine.oeis.a347;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a005.A005117;

/**
 * A347648 Number of partitions of n into at most 2 squarefree parts.
 * @author Gregory Morse
 */
public class A347648 extends FixedPartPartition {

  /** Construct the sequence. */
  public A347648() {
    super(0, new A005117(), 2, false, true);
  }
}
