package irvine.oeis.a286;

import irvine.math.Comparators;
import irvine.math.z.Z;
import irvine.oeis.OrderedPartitionProfile;
import java.util.Arrays;

/**
 * A286349 M\u00f6bius (or Moebius) partition function of partitions listed in the Abramowitz-Stegun order.
 * @author Gregory Morse
 */
public class A286349 extends OrderedPartitionProfile {

  /** Construct the sequence. */
  public A286349() {
    super(1, Comparators.ABRAHAM_STEGUN, false,
            p -> Arrays.stream(p).distinct().count() == p.length ? Z.NEG_ONE.pow(p.length) : Z.ZERO);
  }
}
