package irvine.oeis.a384;

import java.util.Arrays;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.base.BinaryIndexRows;

/**
 * A384879 Numbers whose binary indices have all distinct lengths of maximal anti-runs (increasing by more than 1).
 * @author Gregory Morse
 */
public class A384879 extends FilterSequence {

  /** Construct the sequence. */
  public A384879() {
    super(1, new A000027(), n -> {
      final int[] lengths = BinaryIndexRows.lengths(BinaryIndexRows.indices(n), false);
      return Arrays.stream(lengths).distinct().count() == lengths.length;
    });
  }
}
