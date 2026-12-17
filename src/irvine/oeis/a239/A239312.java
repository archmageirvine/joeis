package irvine.oeis.a239;

import irvine.oeis.DivisorChoicePartitions;

/**
 * A239312 Number of condensed integer partitions of n.
 * @author Gregory Morse
 */
public class A239312 extends DivisorChoicePartitions {

  /** Construct the sequence. */
  public A239312() {
    super(false, 1, Mode.ANY);
  }
}
