package irvine.oeis.a387;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A387181
 * @author Gregory Morse
 */
public class A387181 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A387181() {
    super(true, p -> Arrays.stream(p).allMatch(v -> Arrays.stream(p).filter(k -> k == v).count() <= Functions.SIGMA0.l(v)));
  }
}
