package irvine.oeis.a342;

import java.util.stream.IntStream;

import irvine.math.q.Q;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A342521 Heinz numbers of integer partitions with distinct first quotients.
 * @author Gregory Morse
 */
public class A342521 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A342521() {
    super(true, p -> IntStream.range(1, p.length).mapToObj(k -> new Q(p[k - 1], p[k])).distinct().count() == p.length - 1);
  }
}
