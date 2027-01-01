package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A372887 Number of integer partitions of n whose distinct parts are the binary indices of some prime number.
 * @author Gregory Morse
 */
public class A372887 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A372887() {
    super(0, false, p -> {
      Z value = Z.ZERO;
      for (final int part : p) {
        value = value.setBit(part - 1);
      }
      return value.isProbablePrime();
    });
  }
}
