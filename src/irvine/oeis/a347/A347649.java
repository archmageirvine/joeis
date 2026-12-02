package irvine.oeis.a347;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a005.A005117;

/**
 * A347649 Number of partitions of n into at most 3 squarefree parts.
 * @author Gregory Morse
 */
public class A347649 extends FixedPartPartition {

  /** Construct the sequence. */
  public A347649() {
    super(0, new A005117(), 3, false, true);
  }
}
