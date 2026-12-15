package irvine.oeis.a366;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A366318
 * @author Gregory Morse
 */
public class A366318 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A366318() {
    super(false, p -> p.length == 2 || 2L * p[0] == sum(p));
  }
}
