package irvine.oeis.a339;

import irvine.math.predicate.Predicates;
import irvine.oeis.RepeatedPartSizePartitions;

/**
 * A339219 Number of partitions of n into nonprime parts where every part appears at least 2 times.
 * @author Gregory Morse
 */
public class A339219 extends RepeatedPartSizePartitions {

  /** Construct the sequence. */
  public A339219() {
    super(n -> !Predicates.PRIME.is(n));
  }
}
