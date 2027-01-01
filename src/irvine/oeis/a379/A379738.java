package irvine.oeis.a379;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A379738 Numbers k such that prime(k) and prime(k) + 9*k are anagrams.
 * @author Gregory Morse
 */
public class A379738 extends FilterSequence {

  /** Construct the sequence. */
  public A379738() {
    super(1, new A000027(), k -> {
      final Z p = Functions.PRIME.z(k);
      return Functions.DIGIT_SORT_DESCENDING.z(p).equals(Functions.DIGIT_SORT_DESCENDING.z(p.add(k.multiply(9))));
    });
  }
}
