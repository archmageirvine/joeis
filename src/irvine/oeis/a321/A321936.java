package irvine.oeis.a321;

import irvine.oeis.FilterSequence;
import irvine.oeis.a024.A024619;
import irvine.oeis.partition.PartSizePartitions;

/**
 * A321936 Number of integer partitions of n containing no 1's, prime powers, or squarefree numbers.
 * @author Gregory Morse
 */
public class A321936 extends PartSizePartitions {

  /** Construct the sequence. */
  public A321936() {
    super(0, new FilterSequence(new A024619(), FilterSequence.NONSQUAREFREE));
  }
}
