package irvine.oeis.a359;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;

/**
 * A359330 Composite k for which phi(k) + phi(k') = k, where k' is the arithmetic derivative of k (A003415).
 * @author Gregory Morse
 */
public class A359330 extends FilterSequence {

  /** Construct the sequence. */
  public A359330() {
    super(1, new A002808(), n -> Functions.PHI.z(n).add(Functions.PHI.z(Functions.ARD.z(n))).equals(n));
  }
}
