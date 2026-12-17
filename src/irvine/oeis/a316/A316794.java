package irvine.oeis.a316;

import irvine.oeis.MatulaBranchSequence;
import java.util.Arrays;

/**
 * A316794 Matula-Goebel numbers of aperiodic rooted trees with locally distinct multiplicities.
 * @author Gregory Morse
 */
public class A316794 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A316794() {
    super(v -> {
      final int[] counts = multiplicities(v);
      return aperiodic(v) && Arrays.stream(counts).distinct().count() == counts.length;
    });
  }
}
