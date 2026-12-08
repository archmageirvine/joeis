package irvine.oeis.a339;

import irvine.math.predicate.Predicates;
import irvine.oeis.RepeatedPartSizePartitions;

/**
 * A339221 Number of partitions of n into cubes where every part appears at least 2 times.
 * @author Gregory Morse
 */
public class A339221 extends RepeatedPartSizePartitions {

  /** Construct the sequence. */
  public A339221() {
    super(n -> Predicates.CUBE.is(n));
  }
}
