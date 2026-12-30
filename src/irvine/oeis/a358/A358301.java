package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.FilterIndexSequence;

/**
 * A358301 Main diagonal of array in A358298.
 * @author Gregory Morse
 */
public class A358301 extends FilterIndexSequence {

  /** Construct the sequence. */
  public A358301() {
    super(0, new A358298(), 0, n -> Z.valueOf(2L * n * (n + 1)));
  }
}
