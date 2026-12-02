package irvine.oeis.a307;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a005.A005117;

/**
 * A307815 Number of partitions of n into 3 squarefree parts.
 * @author Gregory Morse
 */
public class A307815 extends FixedPartPartition {

  /** Construct the sequence. */
  public A307815() {
    super(0, new A005117(), 3, false, false);
  }
}
