package irvine.oeis.a228;

import java.util.BitSet;

import irvine.oeis.PartitionPredicateSequence;
import irvine.oeis.a301.A301512;

/**
 * A228117 Number of partitions of n that have hookset {1,2,...,k} for some k.
 * @author Gregory Morse
 */
public class A228117 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A228117() {
    super(0, true, p -> {
      final BitSet hooks = A301512.hookSet(p);
      return hooks.nextClearBit(1) == hooks.length();
    });
  }
}
