package irvine.oeis.a358;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a005.A005117;

/**
 * A358024 Number of partitions of n into at most 3 distinct squarefree parts.
 * @author Gregory Morse
 */
public class A358024 extends FixedPartPartition {

  /** Construct the sequence. */
  public A358024() {
    super(0, new A005117(), 3, true, true);
  }
}
