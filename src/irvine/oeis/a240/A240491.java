package irvine.oeis.a240;

import java.util.Arrays;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A240491
 * @author Gregory Morse
 */
public class A240491 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240491() {
    super(0, false, p -> {
      final int sum = Arrays.stream(p).sum();
      return sum % p.length == 0 && hasMultiplicity(p, sum / p.length);
    });
  }
}
