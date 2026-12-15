package irvine.oeis.a316;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A316428
 * @author Gregory Morse
 */
public class A316428 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A316428() {
    super(true, p -> Arrays.stream(p).allMatch(v -> v % p.length == 0));
  }
}
