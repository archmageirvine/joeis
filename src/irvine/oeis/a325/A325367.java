package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325367
 * @author Gregory Morse
 */
public class A325367 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325367() {
    super(true, p -> distinct(differences(p, true)));
  }
}
