package irvine.oeis.a364;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A364537
 * @author Gregory Morse
 */
public class A364537 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A364537() {
    super(false, p -> Arrays.stream(differences(p, false)).anyMatch(v -> contains(p, -v)));
  }
}
