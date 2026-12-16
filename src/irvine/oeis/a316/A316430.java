package irvine.oeis.a316;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A316430 Heinz numbers of integer partitions whose length is equal to the GCD of all the parts.
 * @author Gregory Morse
 */
public class A316430 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A316430() {
    super(true, p -> Arrays.stream(p).reduce(0, (a, b) -> Functions.GCD.i(a, b)) == p.length);
  }
}
