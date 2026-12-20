package irvine.oeis.a357;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A357678 Numbers k equal to the integer log of the sum of k and its digit reversal.
 * @author Georg Fischer
 */
public class A357678 extends FilterSequence {

  /** Construct the sequence. */
  public A357678() {
    super(1, new A000027(), k -> Functions.SOPFR.z(Functions.REVERSE_AND_ADD.z(k)).equals(k));
  }
}
