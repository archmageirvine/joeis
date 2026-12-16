package irvine.oeis.a241;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A241518 Number of partitions p of n such that #m(1) = #m(2), where #m(i) = number of numbers in p that have multiplicity i.
 * @author Gregory Morse
 */
public class A241518 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A241518() {
    super(0, true, p -> {
      int diff = 0;
      for (int i = 0; i < p.length; ) {
        final int start = i++;
        while (i < p.length && p[i] == p[start]) {
          ++i;
        }
        diff += i - start == 1 ? 1 : i - start == 2 ? -1 : 0;
      }
      return diff == 0;
    });
  }
}
